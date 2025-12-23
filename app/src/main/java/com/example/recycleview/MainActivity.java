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
        examList.add(new Exam("Mathematics", "20 Dec 2025", "10:00 AM"));
        examList.add(new Exam("Physics", "22 Dec 2025", "12:00 PM"));
        examList.add(new Exam("Chemistry", "24 Dec 2025", "09:00 AM"));
        examList.add(new Exam("Coal", "24 Dec 2025", "09:00 AM"));
        examList.add(new Exam("Linear Algebra", "24 Dec 2025", "09:00 AM"));
        examList.add(new Exam("Calculus", "24 Dec 2025", "09:00 AM"));
        examList.add(new Exam("Mobile Computing", "24 Dec 2025", "09:00 AM"));

        adapter = new ExamAdapter(examList);
        recyclerView.setAdapter(adapter);
    }
}
