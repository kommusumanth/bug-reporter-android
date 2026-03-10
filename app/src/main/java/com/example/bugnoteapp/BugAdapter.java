package com.example.bugnoteapp;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class BugAdapter extends RecyclerView.Adapter<BugAdapter.ViewHolder>{

    ArrayList<Bug> bugList;

    public BugAdapter(ArrayList<Bug> bugList){
        this.bugList = bugList;
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent,int viewType){

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_bug,parent,false);

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder,int position){

        Bug bug = bugList.get(position);

        holder.title.setText(bug.getTitle());
        holder.comment.setText(bug.getComment());
        holder.analysis.setText(bug.getAnalysis());
        holder.priority.setText("Priority: " + bug.getPriority());
        holder.status.setText("Status: " + bug.getStatus());

        holder.date.setText("Date: " + bug.getDate());
        holder.device.setText("Device: " + bug.getDevice());
    }

    @Override
    public int getItemCount(){
        return bugList.size();
    }

    public void filterList(ArrayList<Bug> filteredList){
        bugList = filteredList;
        notifyDataSetChanged();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder{

        TextView title,comment,analysis,priority,status,date,device;

        public ViewHolder(View itemView){

            super(itemView);

            title = itemView.findViewById(R.id.tvTitle);
            comment = itemView.findViewById(R.id.tvComment);
            analysis = itemView.findViewById(R.id.tvAnalysis);
            priority = itemView.findViewById(R.id.tvPriority);
            status = itemView.findViewById(R.id.tvStatus);
            date = itemView.findViewById(R.id.tvDate);
            device = itemView.findViewById(R.id.tvDevice);
        }
    }
}