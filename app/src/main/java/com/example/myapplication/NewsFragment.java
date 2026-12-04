package com.example.myapplication;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import java.util.ArrayList;
import java.util.List;

public class NewsFragment extends Fragment {

    private ListView listViewNews;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_news, container, false);

        listViewNews = view.findViewById(R.id.listViewNews);

        List<String> newsItems = new ArrayList<>();
        newsItems.add("📢 Assignment 3 Submission Deadline Extended to Friday");
        newsItems.add("🎉 Annual University Tech Symposium 2025 Announced");
        newsItems.add("💻 Android Mobile Development Workshop Series Starts Next Week");
        newsItems.add("📚 Campus Digital Library Access & Online Repository Guide");
        newsItems.add("🏆 Hackathon 2025 Registration is Now Open for Students");
        newsItems.add("🔔 Midterm Examination Schedule and Room Allocation Posted");
        newsItems.add("🚀 Cloud Computing & AI Guest Lecture on Saturday");

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                requireContext(),
                android.R.layout.simple_list_item_1,
                newsItems
        );

        listViewNews.setAdapter(adapter);

        listViewNews.setOnItemClickListener((parent, view1, position, id) -> {
            String item = newsItems.get(position);
            Toast.makeText(requireContext(), "Announcement: " + item, Toast.LENGTH_SHORT).show();
        });

        return view;
    }
}
