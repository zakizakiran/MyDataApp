package com.example.mydataapp.implementation;

import android.content.Context;

import com.example.mydataapp.view.LoginView;

public class LoginPresenter {

    private final LoginView loginView;
    private final SessionManager sessionManager;

    private final String USERNAME = "admin";
    private final String PASSWORD = "admin123";

    public LoginPresenter(LoginView loginView, Context context) {
        this.loginView = loginView;
        this.sessionManager = new SessionManager(context);
    }

    public void checkLoginSession() {
        if (sessionManager.isLoggedIn()) {
            loginView.navigateToHome(sessionManager.getUsername());
        }
    }

    public void login(String username, String password) {
        username = username.trim();
        password = password.trim();

        if (username.isEmpty() || password.isEmpty()) {
            loginView.showError("Username dan password tidak boleh kosong");
            return;
        }

        if (username.equals(USERNAME) && password.equals(PASSWORD)) {
            sessionManager.login(username);
            loginView.showMessage("Login berhasil");
            loginView.navigateToHome(username);
        } else {
            loginView.showError("Username atau password salah");
        }
    }

    public void cancelInput() {
        loginView.clearInput();
        loginView.showMessage("Input berhasil dihapus");
    }
}