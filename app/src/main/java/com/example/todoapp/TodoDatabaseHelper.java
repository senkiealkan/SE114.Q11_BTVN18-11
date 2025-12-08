package com.example.todoapp;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.lang.reflect.Type;
import java.util.ArrayList;

public class TodoDatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "todoapp.db";
    private static final int DATABASE_VERSION = 1;

    // Table Names
    private static final String TABLE_TODOS = "todos";

    // TODOS Table - column names
    private static final String KEY_ID = "id";
    private static final String KEY_TITLE = "title";
    private static final String KEY_DESCRIPTION = "description";
    private static final String KEY_DATE = "date";
    private static final String KEY_DEADLINE = "deadline";
    private static final String KEY_STATUS = "status";
    private static final String KEY_CONTACTS = "contacts"; // Storing contacts as JSON

    // Table Create Statements
    private static final String CREATE_TABLE_TODOS = "CREATE TABLE "
            + TABLE_TODOS + "(" + KEY_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + KEY_TITLE + " TEXT," + KEY_DESCRIPTION + " TEXT," + KEY_DATE
            + " TEXT," + KEY_DEADLINE + " TEXT," + KEY_STATUS + " INTEGER,"
            + KEY_CONTACTS + " TEXT" + ")";

    public TodoDatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(CREATE_TABLE_TODOS);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_TODOS);
        onCreate(db);
    }

    public long addTodo(Todo todo) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(KEY_TITLE, todo.getTitle());
        values.put(KEY_DESCRIPTION, todo.getDescription());
        values.put(KEY_DATE, todo.getDate());
        values.put(KEY_DEADLINE, todo.getDeadline());
        values.put(KEY_STATUS, todo.isStatus() ? 1 : 0);
        values.put(KEY_CONTACTS, new Gson().toJson(todo.getContacts()));

        long id = db.insert(TABLE_TODOS, null, values);
        db.close();
        return id;
    }

    public ArrayList<Todo> getAllTodos() {
        ArrayList<Todo> todoList = new ArrayList<>();
        String selectQuery = "SELECT  * FROM " + TABLE_TODOS;
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor c = db.rawQuery(selectQuery, null);

        if (c.moveToFirst()) {
            // Get column indices once, before the loop
            int idCol = c.getColumnIndexOrThrow(KEY_ID);
            int titleCol = c.getColumnIndexOrThrow(KEY_TITLE);
            int descriptionCol = c.getColumnIndexOrThrow(KEY_DESCRIPTION);
            int dateCol = c.getColumnIndexOrThrow(KEY_DATE);
            int deadlineCol = c.getColumnIndexOrThrow(KEY_DEADLINE);
            int statusCol = c.getColumnIndexOrThrow(KEY_STATUS);
            int contactsCol = c.getColumnIndexOrThrow(KEY_CONTACTS);

            do {
                long id = c.getLong(idCol);
                String title = c.getString(titleCol);
                String description = c.getString(descriptionCol);
                String date = c.getString(dateCol);
                String deadline = c.getString(deadlineCol);
                boolean status = c.getInt(statusCol) == 1;
                String contactsJson = c.getString(contactsCol);

                Type type = new TypeToken<ArrayList<Contact>>() {}.getType();
                ArrayList<Contact> contacts = new Gson().fromJson(contactsJson, type);

                todoList.add(new Todo(id, title, description, date, deadline, status, contacts));
            } while (c.moveToNext());
        }
        c.close();
        db.close();
        return todoList;
    }

    public int updateTodo(Todo todo) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(KEY_TITLE, todo.getTitle());
        values.put(KEY_DESCRIPTION, todo.getDescription());
        values.put(KEY_DATE, todo.getDate());
        values.put(KEY_DEADLINE, todo.getDeadline());
        values.put(KEY_STATUS, todo.isStatus() ? 1 : 0);
        values.put(KEY_CONTACTS, new Gson().toJson(todo.getContacts()));

        int rowsAffected = db.update(TABLE_TODOS, values, KEY_ID + " = ?",
                new String[]{String.valueOf(todo.getId())});
        db.close();
        return rowsAffected;
    }

    public void deleteTodo(long todoId) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE_TODOS, KEY_ID + " = ?",
                new String[]{String.valueOf(todoId)});
        db.close();
    }

    public void deleteSelectedTodos() {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE_TODOS, KEY_STATUS + " = ?", new String[]{"1"});
        db.close();
    }

    public void selectAllTodos() {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(KEY_STATUS, 1);
        db.update(TABLE_TODOS, values, null, null);
        db.close();
    }
}
