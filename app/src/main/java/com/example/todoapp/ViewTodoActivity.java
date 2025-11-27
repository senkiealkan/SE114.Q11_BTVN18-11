package com.example.todoapp;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

public class ViewTodoActivity extends AppCompatActivity {

    private int position;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_todo);

        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        TextView textViewTitle = findViewById(R.id.textViewTitle);
        TextView textViewDescription = findViewById(R.id.textViewDescription);
        TextView textViewDate = findViewById(R.id.textViewDate);
        TextView textViewDeadline = findViewById(R.id.textViewDeadline);
        TextView textViewStatus = findViewById(R.id.textViewStatus);
        Button buttonDelete = findViewById(R.id.buttonDelete);

        Intent intent = getIntent();
        if (intent != null && intent.getExtras() != null) {
            position = intent.getIntExtra("position", -1);
            String title = intent.getStringExtra("title");
            String description = intent.getStringExtra("description");
            String date = intent.getStringExtra("date");
            String deadline = intent.getStringExtra("deadline");
            boolean status = intent.getBooleanExtra("status", false);

            textViewTitle.setText("Title: " + title);
            textViewDescription.setText("Description: " + description);
            textViewDate.setText("Date: " + date);
            textViewDeadline.setText("Deadline: " + deadline);
            textViewStatus.setText("Status: " + (status ? "Completed" : "Pending"));
        }

        buttonDelete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent resultIntent = new Intent();
                resultIntent.putExtra("position", position);
                setResult(RESULT_OK, resultIntent);
                finish();
            }
        });
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
