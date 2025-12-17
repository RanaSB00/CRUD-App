package com.example.crud.activities;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.crud.R;
import com.example.crud.database.DBHelper;

public class SignUp extends AppCompatActivity {

    EditText etUsername, etEmail, etPassword, etDob;
    Button btnSignup;
    DBHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_signup);

        etUsername = findViewById(R.id.etUsername);
        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        etDob = findViewById(R.id.etDob);
        btnSignup = findViewById(R.id.btnSignup);

        db = new DBHelper(this);

        btnSignup.setOnClickListener(v -> {
            boolean inserted = db.insertUser(
                    etUsername.getText().toString(),
                    etEmail.getText().toString(),
                    etPassword.getText().toString(),
                    etDob.getText().toString()
            );

            if (inserted)
                Toast.makeText(this, "User Registered", Toast.LENGTH_SHORT).show();
            else
                Toast.makeText(this, "User already exists", Toast.LENGTH_SHORT).show();
        });
    }
}
