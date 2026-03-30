package com.example.utamustudentelectionapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class OnboardingActivity extends AppCompatActivity {

    private Button btnLogin, btnSignup;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_onboarding);

        btnLogin = findViewById(R.id.btnLogin);
        btnSignup = findViewById(R.id.btnSignup);

        btnLogin.setOnClickListener(v -> {
            // For now, go to MainActivity until Login screen is created
            startActivity(new Intent(OnboardingActivity.this, MainActivity.class));
            finish();
        });

        btnSignup.setOnClickListener(v -> {
            // For now, go to MainActivity until Signup screen is created
            startActivity(new Intent(OnboardingActivity.this, MainActivity.class));
            finish();
        });
    }
}