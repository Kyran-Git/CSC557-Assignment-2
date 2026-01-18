package com.example.indivi2;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Button btnAbout = findViewById(R.id.btn_about);
        Button btnHobbies = findViewById(R.id.btn_hobbies);
        Button btnSkills = findViewById(R.id.btn_skills);
        Button btnResume = findViewById(R.id.btn_resume);
        Button btnUiTM = findViewById(R.id.btn_uitm);
        Button btnIStudent = findViewById(R.id.btn_istudent);

        btnAbout.setOnClickListener(v -> startActivity(new Intent(this, AboutActivity.class)));
        btnHobbies.setOnClickListener(v -> startActivity(new Intent(this, HobbiesActivity.class)));
        btnSkills.setOnClickListener(v -> startActivity(new Intent(this, SkillsActivity.class)));
        btnResume.setOnClickListener(v -> startActivity(new Intent(this, ResumeActivity.class)));
        btnUiTM.setOnClickListener(v -> startActivity(new Intent(this, UiTMActivity.class)));
        btnIStudent.setOnClickListener(v -> startActivity(new Intent(this, IStudentActivity.class)));
    }
}