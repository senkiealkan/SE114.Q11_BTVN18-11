package com.example.todoapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class AddTodoActivity extends AppCompatActivity {

    private static final int SELECT_CONTACTS_REQUEST = 102;
    private ArrayList<Contact> selectedContacts = new ArrayList<>();
    private TextView selectedContactsTextView;
    private TodoDatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_todo);

        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        dbHelper = new TodoDatabaseHelper(this);

        EditText editTextTitle = findViewById(R.id.editTextTitle);
        EditText editTextDescription = findViewById(R.id.editTextDescription);
        EditText editTextDate = findViewById(R.id.editTextDate);
        EditText editTextDeadline = findViewById(R.id.editTextDeadline);
        CheckBox checkBoxStatus = findViewById(R.id.checkBoxStatus);
        Button buttonSave = findViewById(R.id.buttonSave);
        Button addContactsButton = findViewById(R.id.addContactsButton);
        selectedContactsTextView = findViewById(R.id.selectedContactsTextView);

        addContactsButton.setOnClickListener(v -> {
            Intent intent = new Intent(AddTodoActivity.this, SelectContactsActivity.class);
            startActivityForResult(intent, SELECT_CONTACTS_REQUEST);
        });

        buttonSave.setOnClickListener(v -> {
            String title = editTextTitle.getText().toString();
            String description = editTextDescription.getText().toString();
            String date = editTextDate.getText().toString();
            String deadline = editTextDeadline.getText().toString();
            boolean status = checkBoxStatus.isChecked();

            Todo newTodo = new Todo(title, description, date, deadline, status, selectedContacts);
            dbHelper.addTodo(newTodo);

            setResult(RESULT_OK);
            finish();
        });
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == SELECT_CONTACTS_REQUEST && resultCode == RESULT_OK && data != null) {
            ArrayList<Contact> returnedContacts = (ArrayList<Contact>) data.getSerializableExtra("selectedContacts");
            if (returnedContacts != null) {
                selectedContacts.clear();
                selectedContacts.addAll(returnedContacts);
                updateSelectedContactsTextView();
            }
        }
    }

    private void updateSelectedContactsTextView() {
        StringBuilder contactsStr = new StringBuilder("Selected Contacts:\n");
        for (Contact contact : selectedContacts) {
            contactsStr.append(contact.getName()).append(" - ").append(contact.getPhoneNumber()).append("\n");
        }
        selectedContactsTextView.setText(contactsStr.toString());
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
