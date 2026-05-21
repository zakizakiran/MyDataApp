package com.example.mydataapp.implementation;

import android.content.Context;

import com.example.mydataapp.view.HomeView;

public class HomePresenter {
    private final HomeView homeView;
    private final SessionManager sessionManager;

    public HomePresenter(HomeView homeView, Context context) {
        this.homeView = homeView;
        this.sessionManager = new SessionManager(context);
    }

    public void checkSession() {
        if (!sessionManager.isLoggedIn()) {
            homeView.navigateToLogin();
        } else {
            homeView.showWelcome(sessionManager.getUsername());
        }
    }

    public void addStudent(String nim, String nama, String prodi, String kelas, String alamat, String email) {
        nim = nim.trim();
        nama = nama.trim();
        prodi = prodi.trim();
        kelas = kelas.trim();
        alamat = alamat.trim();
        email = email.trim();

        if (nim.isEmpty() || nama.isEmpty() || prodi.isEmpty() || kelas.isEmpty() || alamat.isEmpty() || email.isEmpty()) {
            homeView.showMessage("Semua data wajib diisi");
            return;
        }

        Student student = new Student(nim, nama, prodi, kelas, alamat, email);

        homeView.addStudentToList(student);
        homeView.clearForm();
        homeView.showMessage("Data berhasil ditambahkan");
    }

    public void logout() {
        sessionManager.logout();
        homeView.showMessage("Berhasil keluar");
        homeView.navigateToLogin();
    }
}