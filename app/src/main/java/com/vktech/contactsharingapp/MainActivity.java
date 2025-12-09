package com.vktech.contactsharingapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText nameET, phoneET, emailET;
    Button btn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        nameET = findViewById(R.id.name);
        phoneET = findViewById(R.id.phone);
        emailET = findViewById(R.id.email);
        btn = findViewById(R.id.share);

        btn.setOnClickListener(v -> {
            String name = nameET.getText().toString().trim();
            String phone = phoneET.getText().toString().trim();
            String email = emailET.getText().toString().trim();

            // Validation: Check if fields are empty
            if (name.isEmpty() || phone.isEmpty() || email.isEmpty()) {
                Toast.makeText(MainActivity.this, "Please enter all details!", Toast.LENGTH_SHORT).show();
            } else {
                // Success Toast
                Toast.makeText(MainActivity.this, "Details Saved!", Toast.LENGTH_SHORT).show();

                // Open ConfirmationActivity with entered data
                Intent i = new Intent(this, ConfirmationActivity.class);
                i.putExtra("username", name);
                i.putExtra("phone", phone);
                i.putExtra("email", email);
                startActivity(i);
            }
        });
    }
}