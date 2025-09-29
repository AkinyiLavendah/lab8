package com.example.lab8;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;

public class AddTaskActivity extends AppCompatActivity {

    public static final String EXTRA_TASK_TITLE = "task_title";
    public static final int RESULT_OK = 1;

    private EditText inputTitle;
    private Button btnSave, btnCancel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);






        btnSave.setOnClickListener(v -> {
            String title = inputTitle.getText().toString().trim();
            if (!title.isEmpty()) {
                Intent data = new Intent();
                data.putExtra(EXTRA_TASK_TITLE, title);
                setResult(RESULT_OK, data);
                finish();
            } else {
                inputTitle.setError("Enter a task");
            }
        });

        btnCancel.setOnClickListener(v -> {
            setResult(RESULT_CANCELED);
            finish();
        });
    }
}
