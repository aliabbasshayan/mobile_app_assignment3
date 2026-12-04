package com.example.myapplication;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.List;

public class CourseListFragment extends Fragment implements CourseAdapter.OnCourseActionListener {

    private RecyclerView recyclerView;
    private TextView tvEmptyView;
    private FloatingActionButton fabAddCourse;

    private DatabaseHelper databaseHelper;
    private CourseAdapter adapter;
    private List<CourseItem> courseList;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_course_list, container, false);

        recyclerView = view.findViewById(R.id.recyclerViewCourses);
        tvEmptyView = view.findViewById(R.id.tvEmptyView);
        fabAddCourse = view.findViewById(R.id.fabAddCourse);

        Context context = requireContext();
        databaseHelper = new DatabaseHelper(context);

        recyclerView.setLayoutManager(new LinearLayoutManager(context));

        fabAddCourse.setOnClickListener(v -> showCourseDialog(null));

        loadCourses();

        return view;
    }

    public void loadCourses() {
        courseList = databaseHelper.getAllCourses();
        if (adapter == null) {
            adapter = new CourseAdapter(requireContext(), courseList, this);
            recyclerView.setAdapter(adapter);
        } else {
            adapter.updateList(courseList);
        }

        if (courseList.isEmpty()) {
            tvEmptyView.setVisibility(View.VISIBLE);
            recyclerView.setVisibility(View.GONE);
        } else {
            tvEmptyView.setVisibility(View.GONE);
            recyclerView.setVisibility(View.VISIBLE);
        }
    }

    @Override
    public void onCourseClick(CourseItem course) {
        showCourseDetailsDialog(course);
    }

    @Override
    public void onCourseEdit(CourseItem course) {
        showCourseDialog(course);
    }

    @Override
    public void onCourseDelete(CourseItem course) {
        confirmDeleteCourse(course);
    }

    @Override
    public boolean onContextItemSelected(@NonNull MenuItem item) {
        int itemId = item.getItemId();
        int position = -1;

        try {
            // Retrieve position if triggered from RecyclerView holder
            position = ((CourseAdapter) recyclerView.getAdapter()).getItemCount() > 0 ? 0 : -1;
        } catch (Exception ignored) {
        }

        if (itemId == R.id.action_context_view) {
            Toast.makeText(requireContext(), "Context Menu: View Details", Toast.LENGTH_SHORT).show();
            return true;
        } else if (itemId == R.id.action_context_edit) {
            Toast.makeText(requireContext(), "Context Menu: Edit Action", Toast.LENGTH_SHORT).show();
            return true;
        } else if (itemId == R.id.action_context_delete) {
            Toast.makeText(requireContext(), "Context Menu: Delete Action", Toast.LENGTH_SHORT).show();
            return true;
        }

        return super.onContextItemSelected(item);
    }

    private void showCourseDetailsDialog(CourseItem course) {
        new AlertDialog.Builder(requireContext())
                .setTitle(course.getTitle() + " (" + course.getCode() + ")")
                .setMessage("Category: " + course.getCategory() + "\n" +
                        "Instructor: " + course.getInstructor() + "\n\n" +
                        "Description:\n" + course.getDescription())
                .setPositiveButton("Close", (dialog, which) -> dialog.dismiss())
                .setNeutralButton("Edit", (dialog, which) -> showCourseDialog(course))
                .show();
    }

    public void showCourseDialog(@Nullable CourseItem courseToEdit) {
        AlertDialog.Builder builder = new AlertDialog.Builder(requireContext());
        View dialogView = LayoutInflater.from(requireContext()).inflate(R.layout.dialog_add_course, null);
        builder.setView(dialogView);

        TextView tvDialogTitle = dialogView.findViewById(R.id.tvDialogTitle);
        EditText etTitle = dialogView.findViewById(R.id.etDialogCourseTitle);
        EditText etCode = dialogView.findViewById(R.id.etDialogCourseCode);
        EditText etCategory = dialogView.findViewById(R.id.etDialogCourseCategory);
        EditText etInstructor = dialogView.findViewById(R.id.etDialogCourseInstructor);
        EditText etDescription = dialogView.findViewById(R.id.etDialogCourseDescription);

        boolean isEditing = (courseToEdit != null);
        if (isEditing) {
            tvDialogTitle.setText("Edit Course");
            etTitle.setText(courseToEdit.getTitle());
            etCode.setText(courseToEdit.getCode());
            etCategory.setText(courseToEdit.getCategory());
            etInstructor.setText(courseToEdit.getInstructor());
            etDescription.setText(courseToEdit.getDescription());
        } else {
            tvDialogTitle.setText("Add New Course");
        }

        builder.setPositiveButton(isEditing ? "Update" : "Save", (dialog, which) -> {
            String title = etTitle.getText().toString().trim();
            String code = etCode.getText().toString().trim();
            String category = etCategory.getText().toString().trim();
            String instructor = etInstructor.getText().toString().trim();
            String description = etDescription.getText().toString().trim();

            if (title.isEmpty() || code.isEmpty()) {
                Toast.makeText(requireContext(), "Title and Code are required", Toast.LENGTH_SHORT).show();
                return;
            }

            if (isEditing) {
                courseToEdit.setTitle(title);
                courseToEdit.setCode(code);
                courseToEdit.setCategory(category.isEmpty() ? "General" : category);
                courseToEdit.setInstructor(instructor.isEmpty() ? "Faculty" : instructor);
                courseToEdit.setDescription(description);
                databaseHelper.updateCourse(courseToEdit);
                Toast.makeText(requireContext(), "Course updated!", Toast.LENGTH_SHORT).show();
            } else {
                CourseItem newCourse = new CourseItem(title, code,
                        category.isEmpty() ? "General" : category,
                        description,
                        instructor.isEmpty() ? "Faculty" : instructor);
                databaseHelper.insertCourse(newCourse);
                Toast.makeText(requireContext(), "Course added to SQLite database!", Toast.LENGTH_SHORT).show();
            }

            loadCourses();
        });

        builder.setNegativeButton("Cancel", (dialog, which) -> dialog.dismiss());
        builder.create().show();
    }

    private void confirmDeleteCourse(CourseItem course) {
        new AlertDialog.Builder(requireContext())
                .setTitle("Delete Course")
                .setMessage("Are you sure you want to delete '" + course.getTitle() + "'?")
                .setPositiveButton("Delete", (dialog, which) -> {
                    databaseHelper.deleteCourse(course.getId());
                    Toast.makeText(requireContext(), "Course deleted", Toast.LENGTH_SHORT).show();
                    loadCourses();
                })
                .setNegativeButton("Cancel", null)
                .show();
    }
}
