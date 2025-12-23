package com.example.recycleview;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    ExamAdapter adapter;
    List<Exam> examList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        examList = new ArrayList<>();

        examList.add(new Exam(
                "Math Exam",
                "May 23, 2025",
                "Best of Luck",
                R.drawable.schedule,
                R.drawable.school
        ));

        examList.add(new Exam(
                "Physics Exam",
                "May 25, 2025",
                "Do Your Best",
                R.drawable.schedule,
                R.drawable.school
        ));

        examList.add(new Exam(
                "Chemistry Exam",
                "May 27, 2025",
                "You Can Do It",
                R.drawable.schedule,
                R.drawable.school
        ));

        adapter = new ExamAdapter(examList);
        recyclerView.setAdapter(adapter);
    }
}
