package com.example.crud.activities;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.crud.R;
import com.example.crud.database.DBHelper;

public class Update extends AppCompatActivity {

    EditText etNewUsername;
    Button btnUpdate, btnDelete;
    DBHelper db;
    String email;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        etNewUsername = findViewById(R.id.etNewUsername);
        btnUpdate = findViewById(R.id.btnUpdate);
        btnDelete = findViewById(R.id.btnDelete);

        email = getIntent().getStringExtra("email");
        db = new DBHelper(this);

        btnUpdate.setOnClickListener(v -> {
            boolean updated = db.updateUsername(email, etNewUsername.getText().toString());
            if (updated)
                Toast.makeText(this, "Profile Updated", Toast.LENGTH_SHORT).show();
        });

        btnDelete.setOnClickListener(v -> {
            boolean deleted = db.deleteUser(email);
            if (deleted) {
                Toast.makeText(this, "Account Deleted", Toast.LENGTH_SHORT).show();
                finish();
            }
        });
    }
}
