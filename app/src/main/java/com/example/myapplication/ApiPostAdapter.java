package com.example.myapplication;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class ApiPostAdapter extends RecyclerView.Adapter<ApiPostAdapter.PostViewHolder> {

    public static class ApiPost {
        private final int id;
        private final String title;
        private final String body;

        public ApiPost(int id, String title, String body) {
            this.id = id;
            this.title = title;
            this.body = body;
        }

        public int getId() { return id; }
        public String getTitle() { return title; }
        public String getBody() { return body; }
    }

    private final List<ApiPost> postList;

    public ApiPostAdapter(List<ApiPost> postList) {
        this.postList = postList;
    }

    @NonNull
    @Override
    public PostViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_api_post, parent, false);
        return new PostViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull PostViewHolder holder, int position) {
        ApiPost post = postList.get(position);
        holder.tvPostId.setText("API Post #" + post.getId());
        holder.tvPostTitle.setText(post.getTitle());
        holder.tvPostBody.setText(post.getBody());
    }

    @Override
    public int getItemCount() {
        return postList.size();
    }

    static class PostViewHolder extends RecyclerView.ViewHolder {
        TextView tvPostId, tvPostTitle, tvPostBody;

        public PostViewHolder(@NonNull View itemView) {
            super(itemView);
            tvPostId = itemView.findViewById(R.id.tvPostId);
            tvPostTitle = itemView.findViewById(R.id.tvPostTitle);
            tvPostBody = itemView.findViewById(R.id.tvPostBody);
        }
    }
}
