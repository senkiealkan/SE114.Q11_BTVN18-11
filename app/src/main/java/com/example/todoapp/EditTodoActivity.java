package com.example.todoapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

public class EditTodoActivity extends AppCompatActivity {

    private int position;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_todo);

        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        EditText editTextTitle = findViewById(R.id.editTextTitle);
        EditText editTextDescription = findViewById(R.id.editTextDescription);
        EditText editTextDate = findViewById(R.id.editTextDate);
        EditText editTextDeadline = findViewById(R.id.editTextDeadline);
        CheckBox checkBoxStatus = findViewById(R.id.checkBoxStatus);
        Button buttonSave = findViewById(R.id.buttonSave);

        Intent intent = getIntent();
        if (intent != null && intent.getExtras() != null) {
            position = intent.getIntExtra("position", -1);
            Todo todo = (Todo) intent.getSerializableExtra("todo");

            if (todo != null) {
                editTextTitle.setText(todo.getTitle());
                editTextDescription.setText(todo.getDescription());
                editTextDate.setText(todo.getDate());
                editTextDeadline.setText(todo.getDeadline());
                checkBoxStatus.setChecked(todo.isStatus());
            }
        }

        buttonSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String title = editTextTitle.getText().toString();
                String description = editTextDescription.getText().toString();
                String date = editTextDate.getText().toString();
                String deadline = editTextDeadline.getText().toString();
                boolean status = checkBoxStatus.isChecked();

                Todo updatedTodo = new Todo(title, description, date, deadline, status);

                Intent resultIntent = new Intent();
                resultIntent.putExtra("updatedTodo", updatedTodo);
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
