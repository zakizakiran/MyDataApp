package com.example.mydataapp.view;

public interface LoginView {
    void showMessage(String message);
    void showError(String message);
    void clearInput();
    void navigateToHome(String username);
}

