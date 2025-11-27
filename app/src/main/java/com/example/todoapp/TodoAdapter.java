package com.example.todoapp;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.CheckBox;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.List;

public class TodoAdapter extends ArrayAdapter<Todo> {

    public TodoAdapter(@NonNull Context context, @NonNull List<Todo> objects) {
        super(context, 0, objects);
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(getContext()).inflate(R.layout.list_item_todo, parent, false);
        }

        Todo todo = getItem(position);

        TextView textViewTitle = convertView.findViewById(R.id.textViewTitle);
        CheckBox checkBox = convertView.findViewById(R.id.checkBox);

        if (todo != null) {
            textViewTitle.setText(todo.getTitle());
            checkBox.setChecked(todo.isStatus());

            checkBox.setOnClickListener(v -> {
                todo.setStatus(checkBox.isChecked());
            });
        }

        return convertView;
    }
}
