package com.example.mydataapp.view;

import com.example.mydataapp.implementation.Student;

public interface HomeView {
    void showWelcome(String username);
    void showMessage(String message);
    void addStudentToList(Student student);
    void clearForm();
    void navigateToLogin();
}
