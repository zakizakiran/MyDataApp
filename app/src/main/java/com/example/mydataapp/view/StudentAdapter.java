package com.example.mydataapp.view;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import com.example.mydataapp.R;
import com.example.mydataapp.implementation.Student;

import java.util.ArrayList;

public class StudentAdapter extends BaseAdapter {

    private Activity activity;
    private ArrayList<Student> studentList;
    private LayoutInflater inflater;

    public StudentAdapter(Activity activity, ArrayList<Student> studentList) {
        this.activity = activity;
        this.studentList = studentList;
        this.inflater = activity.getLayoutInflater();
    }

    @Override
    public int getCount() {
        return studentList.size();
    }

    @Override
    public Object getItem(int position) {
        return studentList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        ViewHolder holder;

        if (convertView == null) {
            convertView = inflater.inflate(R.layout.item_student_card, parent, false);

            holder = new ViewHolder();
            holder.tvNama = convertView.findViewById(R.id.tvNama);
            holder.tvNim = convertView.findViewById(R.id.tvNim);
            holder.tvProdi = convertView.findViewById(R.id.tvProdi);
            holder.tvKelas = convertView.findViewById(R.id.tvKelas);
            holder.tvAlamat = convertView.findViewById(R.id.tvAlamat);
            holder.tvEmail = convertView.findViewById(R.id.tvEmail);

            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        Student student = studentList.get(position);

        holder.tvNama.setText(student.getNama());
        holder.tvNim.setText("NIM: " + student.getNim());
        holder.tvProdi.setText(student.getProdi());
        holder.tvKelas.setText(student.getKelas());
        holder.tvAlamat.setText(student.getAlamat());
        holder.tvEmail.setText(student.getEmail());

        return convertView;
    }

    static class ViewHolder {
        TextView tvNama, tvNim, tvProdi, tvKelas, tvAlamat, tvEmail;
    }
}