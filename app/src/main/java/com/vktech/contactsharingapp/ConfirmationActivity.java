package com.vktech.contactsharingapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ConfirmationActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_confirmation);

        TextView text = findViewById(R.id.text);
        Button btnconfirm = findViewById(R.id.btnconfirm);

        // Get data from Intent
        Intent intent = getIntent();
        String name = intent.getStringExtra("username");
        String phone = intent.getStringExtra("phone");
        String email = intent.getStringExtra("email");

        // Formatted message
        String message = "Contact Details:\n\n👤 Name: " + name + "\n📞 Phone: " + phone + "\n✉️ E-Mail: " + email;
        text.setText(message);

        btnconfirm.setOnClickListener(v -> {
            // Show Toast
            Toast.makeText(ConfirmationActivity.this, "Opening Share Options...", Toast.LENGTH_SHORT).show();

            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("text/plain");
            shareIntent.putExtra(Intent.EXTRA_TEXT, message);
            startActivity(Intent.createChooser(shareIntent, "Share contact via"));
        });
    }
}