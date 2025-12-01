package com.example.todoapp;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.os.Bundle;
import android.provider.ContactsContract;
import android.util.SparseBooleanArray;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import java.util.ArrayList;

public class SelectContactsActivity extends AppCompatActivity {

    private static final int READ_CONTACTS_REQUEST_CODE = 101;
    private ListView contactsListView;
    private ArrayList<Contact> contactsList;
    private ContactAdapter contactAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_select_contacts);

        contactsListView = findViewById(R.id.contactsListView);
        Button saveContactsButton = findViewById(R.id.saveContactsButton);
        contactsList = new ArrayList<>();
        contactAdapter = new ContactAdapter(this, contactsList);
        contactsListView.setAdapter(contactAdapter);

        if (ContextCompat.checkSelfPermission(this, Manifest.permission.READ_CONTACTS) != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.READ_CONTACTS}, READ_CONTACTS_REQUEST_CODE);
        } else {
            loadContacts();
        }

        saveContactsButton.setOnClickListener(v -> {
            ArrayList<Contact> selectedContacts = new ArrayList<>();
            SparseBooleanArray checkedItems = contactsListView.getCheckedItemPositions();
            for (int i = 0; i < checkedItems.size(); i++) {
                int position = checkedItems.keyAt(i);
                if (checkedItems.valueAt(i)) {
                    selectedContacts.add(contactAdapter.getItem(position));
                }
            }

            Intent resultIntent = new Intent();
            resultIntent.putExtra("selectedContacts", selectedContacts);
            setResult(RESULT_OK, resultIntent);
            finish();
        });
    }

    private void loadContacts() {
        Cursor cursor = getContentResolver().query(ContactsContract.CommonDataKinds.Phone.CONTENT_URI, null, null, null, null);
        if (cursor != null) {
            while (cursor.moveToNext()) {
                String id = cursor.getString(cursor.getColumnIndex(ContactsContract.CommonDataKinds.Phone._ID));
                String name = cursor.getString(cursor.getColumnIndex(ContactsContract.CommonDataKinds.Phone.DISPLAY_NAME));
                String phoneNumber = cursor.getString(cursor.getColumnIndex(ContactsContract.CommonDataKinds.Phone.NUMBER));
                contactsList.add(new Contact(id, name, phoneNumber));
            }
            cursor.close();
            contactAdapter.notifyDataSetChanged();
        }
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == READ_CONTACTS_REQUEST_CODE) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                loadContacts();
            } else {
                Toast.makeText(this, "Permission to read contacts denied.", Toast.LENGTH_SHORT).show();
                finish();
            }
        }
    }
}
