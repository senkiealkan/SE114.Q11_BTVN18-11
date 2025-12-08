package com.example.todoapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private static final int ADD_TODO_REQUEST = 1;
    private static final int EDIT_TODO_REQUEST = 2;

    private ArrayList<Todo> todoList;
    private TodoAdapter todoAdapter;
    private ListView listView;
    private TodoDatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        listView = findViewById(R.id.listView);
        dbHelper = new TodoDatabaseHelper(this);

        loadTodosFromDatabase();

        registerForContextMenu(listView);

        findViewById(R.id.fab).setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AddTodoActivity.class);
            startActivityForResult(intent, ADD_TODO_REQUEST);
        });

        listView.setOnItemClickListener((parent, view, position, id) -> {
            Todo todo = todoList.get(position);
            Intent intent = new Intent(MainActivity.this, ViewTodoActivity.class);
            intent.putExtra("todo", todo);
            startActivity(intent);
        });
    }

    private void loadTodosFromDatabase() {
        todoList = dbHelper.getAllTodos();
        if (todoAdapter == null) {
            todoAdapter = new TodoAdapter(this, todoList);
            listView.setAdapter(todoAdapter);
        } else {
            todoAdapter.clear();
            todoAdapter.addAll(todoList);
            todoAdapter.notifyDataSetChanged();
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadTodosFromDatabase(); // Reload data when returning to the activity
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int itemId = item.getItemId();
        if (itemId == R.id.action_new) {
            Intent intent = new Intent(MainActivity.this, AddTodoActivity.class);
            startActivityForResult(intent, ADD_TODO_REQUEST);
            return true;
        } else if (itemId == R.id.action_select_all) {
            dbHelper.selectAllTodos();
            loadTodosFromDatabase();
            return true;
        } else if (itemId == R.id.action_delete_selected) {
            dbHelper.deleteSelectedTodos();
            loadTodosFromDatabase();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    @Override
    public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo menuInfo) {
        super.onCreateContextMenu(menu, v, menuInfo);
        getMenuInflater().inflate(R.menu.context_menu, menu);
    }

    @Override
    public boolean onContextItemSelected(MenuItem item) {
        AdapterView.AdapterContextMenuInfo info = (AdapterView.AdapterContextMenuInfo) item.getMenuInfo();
        Todo todo = todoList.get(info.position);
        int itemId = item.getItemId();

        if (itemId == R.id.action_edit) {
            Intent intent = new Intent(MainActivity.this, EditTodoActivity.class);
            intent.putExtra("todo", todo);
            startActivityForResult(intent, EDIT_TODO_REQUEST);
            return true;
        } else if (itemId == R.id.action_delete) {
            dbHelper.deleteTodo(todo.getId());
            loadTodosFromDatabase();
            return true;
        }

        return super.onContextItemSelected(item);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == RESULT_OK) {
            // No need to handle results here anymore, onResume will handle reloading.
        }
    }
}
