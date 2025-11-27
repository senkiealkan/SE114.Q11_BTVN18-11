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

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;
import java.util.Iterator;

public class MainActivity extends AppCompatActivity {

    private static final int ADD_TODO_REQUEST = 1;
    private static final int EDIT_TODO_REQUEST = 2;
    private static final int VIEW_TODO_REQUEST = 3;

    private ArrayList<Todo> todoList;
    private TodoAdapter todoAdapter;
    private ListView listView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        listView = findViewById(R.id.listView);
        FloatingActionButton fab = findViewById(R.id.fab);

        todoList = new ArrayList<>();
        todoList.add(new Todo("Task 1", "Description 1", "20/10/2024", "21/10/2024", false));
        todoList.add(new Todo("Task 2", "Description 2", "20/10/2024", "22/10/2024", true));

        todoAdapter = new TodoAdapter(this, todoList);
        listView.setAdapter(todoAdapter);

        registerForContextMenu(listView);

        fab.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AddTodoActivity.class);
            startActivityForResult(intent, ADD_TODO_REQUEST);
        });

        listView.setOnItemClickListener((parent, view, position, id) -> {
            Todo selectedTodo = todoList.get(position);
            Intent intent = new Intent(MainActivity.this, ViewTodoActivity.class);
            intent.putExtra("title", selectedTodo.getTitle());
            intent.putExtra("description", selectedTodo.getDescription());
            intent.putExtra("date", selectedTodo.getDate());
            intent.putExtra("deadline", selectedTodo.getDeadline());
            intent.putExtra("status", selectedTodo.isStatus());
            intent.putExtra("position", position);
            startActivityForResult(intent, VIEW_TODO_REQUEST);
        });
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.main_menu, menu);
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
            for (Todo todo : todoList) {
                todo.setStatus(true);
            }
            todoAdapter.notifyDataSetChanged();
            return true;
        } else if (itemId == R.id.action_delete_selected) {
            Iterator<Todo> iterator = todoList.iterator();
            while (iterator.hasNext()) {
                if (iterator.next().isStatus()) {
                    iterator.remove();
                }
            }
            todoAdapter.notifyDataSetChanged();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    @Override
    public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo menuInfo) {
        super.onCreateContextMenu(menu, v, menuInfo);
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.context_menu, menu);
    }

    @Override
    public boolean onContextItemSelected(MenuItem item) {
        AdapterView.AdapterContextMenuInfo info = (AdapterView.AdapterContextMenuInfo) item.getMenuInfo();
        int position = info.position;
        int itemId = item.getItemId();

        if (itemId == R.id.action_edit) {
            Intent intent = new Intent(MainActivity.this, EditTodoActivity.class);
            intent.putExtra("todo", todoList.get(position));
            intent.putExtra("position", position);
            startActivityForResult(intent, EDIT_TODO_REQUEST);
            return true;
        } else if (itemId == R.id.action_delete) {
            todoList.remove(position);
            todoAdapter.notifyDataSetChanged();
            return true;
        }

        return super.onContextItemSelected(item);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == RESULT_OK && data != null) {
            if (requestCode == ADD_TODO_REQUEST) {
                Todo newTodo = (Todo) data.getSerializableExtra("newTodo");
                if (newTodo != null) {
                    todoList.add(newTodo);
                }
            } else if (requestCode == EDIT_TODO_REQUEST) {
                Todo updatedTodo = (Todo) data.getSerializableExtra("updatedTodo");
                int position = data.getIntExtra("position", -1);
                if (updatedTodo != null && position != -1) {
                    todoList.set(position, updatedTodo);
                }
            } else if (requestCode == VIEW_TODO_REQUEST) {
                int position = data.getIntExtra("position", -1);
                if (position != -1) {
                    todoList.remove(position);
                }
            }
            todoAdapter.notifyDataSetChanged();
        }
    }
}
