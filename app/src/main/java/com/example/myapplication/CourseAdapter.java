package com.example.myapplication;

import android.content.Context;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.widget.PopupMenu;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class CourseAdapter extends RecyclerView.Adapter<CourseAdapter.CourseViewHolder> {

    public interface OnCourseActionListener {
        void onCourseClick(CourseItem course);
        void onCourseEdit(CourseItem course);
        void onCourseDelete(CourseItem course);
    }

    private final Context context;
    private List<CourseItem> courseList;
    private final OnCourseActionListener listener;

    public CourseAdapter(Context context, List<CourseItem> courseList, OnCourseActionListener listener) {
        this.context = context;
        this.courseList = courseList;
        this.listener = listener;
    }

    public void updateList(List<CourseItem> newList) {
        this.courseList = newList;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public CourseViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_course, parent, false);
        return new CourseViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CourseViewHolder holder, int position) {
        CourseItem course = courseList.get(position);

        holder.tvTitle.setText(course.getTitle());
        holder.tvCode.setText(course.getCode());
        holder.tvCategory.setText(course.getCategory());
        holder.tvDescription.setText(course.getDescription());
        holder.tvInstructor.setText("Instructor: " + course.getInstructor());

        // Item Click Listener
        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onCourseClick(course);
            }
        });

        // Popup Menu on 3-dot overflow button
        holder.btnMoreOptions.setOnClickListener(v -> showPopupMenu(v, course));
    }

    @Override
    public int getItemCount() {
        return (courseList != null) ? courseList.size() : 0;
    }

    private void showPopupMenu(View view, CourseItem course) {
        PopupMenu popupMenu = new PopupMenu(context, view);
        popupMenu.getMenuInflater().inflate(R.menu.menu_popup, popupMenu.getMenu());

        popupMenu.setOnMenuItemClickListener(item -> {
            int itemId = item.getItemId();
            if (itemId == R.id.action_popup_view) {
                if (listener != null) listener.onCourseClick(course);
                return true;
            } else if (itemId == R.id.action_popup_edit) {
                if (listener != null) listener.onCourseEdit(course);
                return true;
            } else if (itemId == R.id.action_popup_delete) {
                if (listener != null) listener.onCourseDelete(course);
                return true;
            }
            return false;
        });

        popupMenu.show();
    }

    public class CourseViewHolder extends RecyclerView.ViewHolder implements View.OnCreateContextMenuListener {

        TextView tvTitle, tvCode, tvCategory, tvDescription, tvInstructor;
        ImageButton btnMoreOptions;

        public CourseViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTitle = itemView.findViewById(R.id.tvCourseTitle);
            tvCode = itemView.findViewById(R.id.tvCourseCode);
            tvCategory = itemView.findViewById(R.id.tvCourseCategory);
            tvDescription = itemView.findViewById(R.id.tvCourseDescription);
            tvInstructor = itemView.findViewById(R.id.tvCourseInstructor);
            btnMoreOptions = itemView.findViewById(R.id.btnMoreOptions);

            itemView.setOnCreateContextMenuListener(this);
        }

        @Override
        public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo menuInfo) {
            int position = getAdapterPosition();
            if (position != RecyclerView.NO_POSITION) {
                CourseItem course = courseList.get(position);
                menu.setHeaderTitle(course.getTitle());
                menu.add(0, R.id.action_context_view, 0, "View Details");
                menu.add(0, R.id.action_context_edit, 1, "Edit Course");
                menu.add(0, R.id.action_context_delete, 2, "Delete Course");
            }
        }
    }
}
