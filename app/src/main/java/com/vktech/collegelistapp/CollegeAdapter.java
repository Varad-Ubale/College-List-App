package com.vktech.collegelistapp;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class CollegeAdapter extends RecyclerView.Adapter<CollegeAdapter.ViewHolder> {

    Context context;
    ArrayList<College> collegeList;

    public CollegeAdapter(Context context, ArrayList<College> collegeList) {
        this.context = context;
        this.collegeList = collegeList;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView name, location;

        public ViewHolder(View view) {
            super(view);
            name = view.findViewById(R.id.collegeName);
            location = view.findViewById(R.id.collegeLocation);
        }
    }

    @Override
    public CollegeAdapter.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.college_item, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(CollegeAdapter.ViewHolder holder, int position) {
        College college = collegeList.get(position);
        holder.name.setText(college.getName());
        holder.location.setText(college.getLocation());
    }

    @Override
    public int getItemCount() {
        return collegeList.size();
    }
}