package com.example.mydataapp.presentation;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.example.mydataapp.R;
import com.example.mydataapp.implementation.LoginPresenter;
import com.example.mydataapp.view.LoginView;

public class MainActivity extends AppCompatActivity implements LoginView {

    private EditText etUsername, etPassword;
    private Button btnLogin, btnCancel;
    private LoginPresenter loginPresenter;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etUsername = findViewById(R.id.etUsername);
        etPassword = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);
        btnCancel = findViewById(R.id.btnCancel);

        loginPresenter = new LoginPresenter(this, this);
        loginPresenter.checkLoginSession();

        btnLogin.setOnClickListener(view -> {
            String username = etUsername.getText().toString();
            String password = etPassword.getText().toString();

            loginPresenter.login(username, password);
        });

        btnCancel.setOnClickListener(view -> {
            loginPresenter.cancelInput();
        });
    }

    @Override
    public void showMessage(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }

    @Override
    public void showError(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }

    @Override
    public void clearInput() {
        etUsername.setText("");
        etPassword.setText("");
    }

    @Override
    public void navigateToHome(String username) {
        Intent intent = new Intent(MainActivity.this, HomeActivity.class);
        intent.putExtra("username", username);
        startActivity(intent);
        finish();
    }
}