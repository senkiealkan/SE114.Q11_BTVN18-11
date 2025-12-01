package com.example.todoapp;

import java.io.Serializable;
import java.util.ArrayList;

public class Todo implements Serializable {
    private String title;
    private String description;
    private String date;
    private String deadline;
    private boolean status;
    private ArrayList<Contact> contacts;

    public Todo(String title, String description, String date, String deadline, boolean status) {
        this.title = title;
        this.description = description;
        this.date = date;
        this.deadline = deadline;
        this.status = status;
        this.contacts = new ArrayList<>(); // Initialize the list
    }

    // Overloaded constructor for todos with contacts
    public Todo(String title, String description, String date, String deadline, boolean status, ArrayList<Contact> contacts) {
        this.title = title;
        this.description = description;
        this.date = date;
        this.deadline = deadline;
        this.status = status;
        this.contacts = contacts;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getDeadline() {
        return deadline;
    }

    public void setDeadline(String deadline) {
        this.deadline = deadline;
    }

    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    public ArrayList<Contact> getContacts() {
        return contacts;
    }

    public void setContacts(ArrayList<Contact> contacts) {
        this.contacts = contacts;
    }
}
