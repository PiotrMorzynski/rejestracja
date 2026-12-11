package com.example.rejestracja;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText etEmail;
    private EditText etPassword;
    private EditText etRepeatPassword;
    private Button btnSubmit;
    private TextView tvMessage;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etHaslo);
        etRepeatPassword = findViewById(R.id.etPowtorzHaslo);
        btnSubmit = findViewById(R.id.btnZatwierdz);
        tvMessage = findViewById(R.id.tvKomunikat);
    }}
