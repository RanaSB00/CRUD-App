package com.example.crud.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.crud.R;
import com.example.crud.database.DBHelper;

public class Login extends AppCompatActivity {

    EditText etEmail, etPassword;
    Button btnLogin, btnGoSignup;
    DBHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);
        btnGoSignup = findViewById(R.id.btnGoSignup);

        db = new DBHelper(this);

        btnLogin.setOnClickListener(v -> {
            String email = etEmail.getText().toString().trim();
            String password = etPassword.getText().toString().trim();

            if (db.checkLogin(email, password)) {
                Intent i = new Intent(Login.this, Update.class);
                i.putExtra("email", email);
                startActivity(i);
            } else {
                Toast.makeText(this,
                        "Invalid credentials",
                        Toast.LENGTH_SHORT).show();
            }
        });

        // 👇 THIS WAS MISSING
        btnGoSignup.setOnClickListener(v -> {
            Intent i = new Intent(Login.this, SignUp.class);
            startActivity(i);
        });
    }
}
