package com.example.mydataapp.presentation;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.mydataapp.R;
import com.example.mydataapp.implementation.HomePresenter;
import com.example.mydataapp.implementation.Student;
import com.example.mydataapp.view.HomeView;

public class HomeActivity extends AppCompatActivity implements HomeView {

    private TextView tvAppTitle;

    private EditText etNim;
    private EditText etNama;
    private EditText etProdi;
    private EditText etKelas;
    private EditText etAlamat;
    private EditText etEmail;

    private Button btnTambahData;
    private ImageButton btnLogout;

    private LinearLayout studentContainer;

    private HomePresenter homePresenter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        initView();

        homePresenter = new HomePresenter(this, this);
        homePresenter.checkSession();

        btnTambahData.setOnClickListener(view -> {
            homePresenter.addStudent(
                    etNim.getText().toString(),
                    etNama.getText().toString(),
                    etProdi.getText().toString(),
                    etKelas.getText().toString(),
                    etAlamat.getText().toString(),
                    etEmail.getText().toString()
            );
        });

        btnLogout.setOnClickListener(view -> {
            homePresenter.logout();
        });
    }

    private void initView() {
        tvAppTitle = findViewById(R.id.tvAppTitle);

        etNim = findViewById(R.id.etNim);
        etNama = findViewById(R.id.etNama);
        etProdi = findViewById(R.id.etProdi);
        etKelas = findViewById(R.id.etKelas);
        etAlamat = findViewById(R.id.etAlamat);
        etEmail = findViewById(R.id.etEmail);

        btnTambahData = findViewById(R.id.btnTambahData);
        btnLogout = findViewById(R.id.btnLogout);

        studentContainer = findViewById(R.id.studentContainer);
    }

    @Override
    public void showWelcome(String username) {
        if (username == null || username.isEmpty()) {
            tvAppTitle.setText("Selamat Datang");
        } else {
            tvAppTitle.setText("Selamat Datang, " + username);
        }
    }

    @Override
    public void showMessage(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }

    @Override
    public void addStudentToList(Student student) {
        View cardView = LayoutInflater.from(this)
                .inflate(R.layout.item_student_card, studentContainer, false);

        TextView tvNama = cardView.findViewById(R.id.tvNama);
        TextView tvNim = cardView.findViewById(R.id.tvNim);
        TextView tvProdi = cardView.findViewById(R.id.tvProdi);
        TextView tvKelas = cardView.findViewById(R.id.tvKelas);
        TextView tvAlamat = cardView.findViewById(R.id.tvAlamat);
        TextView tvEmail = cardView.findViewById(R.id.tvEmail);

        tvNama.setText(student.getNama());
        tvNim.setText("NIM: " + student.getNim());
        tvProdi.setText(student.getProdi());
        tvKelas.setText(student.getKelas());
        tvAlamat.setText(student.getAlamat());
        tvEmail.setText(student.getEmail());

        studentContainer.addView(cardView);
    }

    @Override
    public void clearForm() {
        etNim.setText("");
        etNama.setText("");
        etProdi.setText("");
        etKelas.setText("");
        etAlamat.setText("");
        etEmail.setText("");
    }

    @Override
    public void navigateToLogin() {
        Intent intent = new Intent(HomeActivity.this, MainActivity.class);
        startActivity(intent);
        finish();
    }
}