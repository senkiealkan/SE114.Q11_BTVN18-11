package com.example.todoapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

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
        TextView contactsTextView = findViewById(R.id.contactsTextView);
        Button buttonDelete = findViewById(R.id.buttonDelete);

        Intent intent = getIntent();
        if (intent != null && intent.getExtras() != null) {
            position = intent.getIntExtra("position", -1);
            Todo todo = (Todo) intent.getSerializableExtra("todo");

            if (todo != null) {
                textViewTitle.setText("Title: " + todo.getTitle());
                textViewDescription.setText("Description: " + todo.getDescription());
                textViewDate.setText("Date: " + todo.getDate());
                textViewDeadline.setText("Deadline: " + todo.getDeadline());
                textViewStatus.setText("Status: " + (todo.isStatus() ? "Completed" : "Pending"));

                // Display contacts
                StringBuilder contactsStr = new StringBuilder("Contacts:\n");
                if (todo.getContacts() != null && !todo.getContacts().isEmpty()) {
                    for (Contact contact : todo.getContacts()) {
                        contactsStr.append(contact.getName()).append(" - ").append(contact.getPhoneNumber()).append("\n");
                    }
                } else {
                    contactsStr.append("No contacts associated.");
                }
                contactsTextView.setText(contactsStr.toString());
            }
        }

        buttonDelete.setOnClickListener(v -> {
            Intent resultIntent = new Intent();
            resultIntent.putExtra("position", position);
            setResult(RESULT_OK, resultIntent);
            finish();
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
