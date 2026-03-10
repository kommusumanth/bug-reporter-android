package com.example.bugnoteapp;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.SearchView;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.text.DateFormat;
import java.util.ArrayList;
import java.util.Date;

public class MainActivity extends AppCompatActivity {

    EditText etComment;
    Spinner spPriority;

    Button btnSubmitBug;
    Button btnDashboard;

    RecyclerView recyclerView;
    BugAdapter adapter;

    SearchView searchBug;

    public static ArrayList<Bug> bugList = new ArrayList<>();

    Uri screenshotUri;
    Uri pdfUri;
    Uri videoUri;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etComment = findViewById(R.id.etComment);
        spPriority = findViewById(R.id.spPriority);

        btnSubmitBug = findViewById(R.id.btnSubmitBug);
        btnDashboard = findViewById(R.id.btnDashboard);

        recyclerView = findViewById(R.id.recyclerView);
        searchBug = findViewById(R.id.searchBug);

        adapter = new BugAdapter(bugList);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);

        String[] priorities = {"HIGH","MEDIUM","LOW"};

        ArrayAdapter<String> adapterPriority =
                new ArrayAdapter<>(this,
                        android.R.layout.simple_spinner_dropdown_item,
                        priorities);

        spPriority.setAdapter(adapterPriority);

        btnSubmitBug.setOnClickListener(v -> submitBug());

        btnDashboard.setOnClickListener(v -> {

            Intent intent = new Intent(MainActivity.this, DashboardActivity.class);
            startActivity(intent);

        });

        searchBug.setOnQueryTextListener(new SearchView.OnQueryTextListener() {

            @Override
            public boolean onQueryTextSubmit(String query) {
                return false;
            }

            @Override
            public boolean onQueryTextChange(String newText) {

                ArrayList<Bug> filtered = new ArrayList<>();

                for(Bug bug : bugList){

                    if(bug.getComment().toLowerCase().contains(newText.toLowerCase())){
                        filtered.add(bug);
                    }

                }

                adapter.filterList(filtered);

                return true;
            }
        });
    }

    private void submitBug(){

        String description = etComment.getText().toString();

        if(description.isEmpty()){
            Toast.makeText(this,"Enter bug description",Toast.LENGTH_SHORT).show();
            return;
        }

        String crashLog = CrashLogReader.getCrashLog(this);

        String analysis = SmartBugAnalyzer.analyze(description, crashLog);

        String date = DateFormat.getDateTimeInstance().format(new Date());

        String device =
                android.os.Build.MODEL +
                        " Android " +
                        android.os.Build.VERSION.RELEASE;

        String priority = spPriority.getSelectedItem().toString();

        String title = "Bug " + System.currentTimeMillis();

        Bug bug = new Bug(
                title,
                description,
                analysis,
                date,
                device,
                screenshotUri,
                pdfUri,
                videoUri,
                priority,
                crashLog
        );

        bugList.add(bug);

        adapter.notifyDataSetChanged();

        Toast.makeText(this,"Bug Report Created",Toast.LENGTH_SHORT).show();

        etComment.setText("");
    }
}