package com.example.bugnoteapp;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class DashboardActivity extends AppCompatActivity {

    TextView tvTotal;
    TextView tvOpen;
    TextView tvFixed;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        tvTotal = findViewById(R.id.tvTotal);
        tvOpen = findViewById(R.id.tvOpen);
        tvFixed = findViewById(R.id.tvFixed);

        ArrayList<Bug> bugList = MainActivity.bugList;

        int total = bugList.size();
        int open = 0;
        int fixed = 0;

        for(Bug bug : bugList){

            if(bug.getStatus().equals("OPEN")){
                open++;
            }

            if(bug.getStatus().equals("FIXED")){
                fixed++;
            }
        }

        tvTotal.setText("Total Bugs: " + total);
        tvOpen.setText("Open Bugs: " + open);
        tvFixed.setText("Fixed Bugs: " + fixed);
    }
}