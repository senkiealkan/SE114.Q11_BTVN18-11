package com.example.todoapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ViewTodoActivity extends AppCompatActivity {

    private TodoDatabaseHelper dbHelper;
    private Todo currentTodo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_todo);

        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        dbHelper = new TodoDatabaseHelper(this);

        TextView textViewTitle = findViewById(R.id.textViewTitle);
        TextView textViewDescription = findViewById(R.id.textViewDescription);
        TextView textViewDate = findViewById(R.id.textViewDate);
        TextView textViewDeadline = findViewById(R.id.textViewDeadline);
        TextView textViewStatus = findViewById(R.id.textViewStatus);
        TextView contactsTextView = findViewById(R.id.contactsTextView);
        Button buttonDelete = findViewById(R.id.buttonDelete);

        Intent intent = getIntent();
        if (intent != null && intent.getExtras() != null) {
            currentTodo = (Todo) intent.getSerializableExtra("todo");

            if (currentTodo != null) {
                textViewTitle.setText("Title: " + currentTodo.getTitle());
                textViewDescription.setText("Description: " + currentTodo.getDescription());
                textViewDate.setText("Date: " + currentTodo.getDate());
                textViewDeadline.setText("Deadline: " + currentTodo.getDeadline());
                textViewStatus.setText("Status: " + (currentTodo.isStatus() ? "Completed" : "Pending"));

                // Display contacts
                StringBuilder contactsStr = new StringBuilder("Contacts:\n");
                if (currentTodo.getContacts() != null && !currentTodo.getContacts().isEmpty()) {
                    for (Contact contact : currentTodo.getContacts()) {
                        contactsStr.append(contact.getName()).append(" - ").append(contact.getPhoneNumber()).append("\n");
                    }
                } else {
                    contactsStr.append("No contacts associated.");
                }
                contactsTextView.setText(contactsStr.toString());
            }
        }

        buttonDelete.setOnClickListener(v -> {
            if (currentTodo != null) {
                dbHelper.deleteTodo(currentTodo.getId());
                setResult(RESULT_OK); // Signal that a change was made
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
