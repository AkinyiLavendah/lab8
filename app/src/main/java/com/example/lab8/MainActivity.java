package com.example.lab8;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity implements TaskAdapter.OnTaskChangedListener {

    private RecyclerView recyclerView;

    private ArrayList<String> taskList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);




        // Initialize task list
        taskList = new ArrayList<>();
        taskList.add("Sample Task 1");
        taskList.add("Sample Task 2");

        // Setup adapter

        recyclerView.setLayoutManager(new LinearLayoutManager(this));

    }

    // ✅ Implement the required interface methods
    @Override
    public void onTaskAdded(String task) {
        taskList.add(task);

    }

    @Override
    public void onTaskDeleted(int position) {
        if (position >= 0 && position < taskList.size()) {
            taskList.remove(position);

        }
    }

    @Override
    public void onTaskCompleted(int position, boolean isCompleted) {
        // Example: just print or handle completion state
        if (position >= 0 && position < taskList.size()) {
            String task = taskList.get(position);
            if (isCompleted) {
                System.out.println("Completed: " + task);
            } else {
                System.out.println("Uncompleted: " + task);
            }
        }
    }
}
