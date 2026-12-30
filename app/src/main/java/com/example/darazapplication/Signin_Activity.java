package com.example.darazapplication;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Signin_Activity extends AppCompatActivity {
    EditText Email;
    Button btnContinue, btnCreateAccount;
    ProgressBar progressBar;
    TextView Forgot;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_signin);


        Email = findViewById(R.id.Email);
        btnContinue = findViewById(R.id.btnContinue);
        btnCreateAccount = findViewById(R.id.btnCreateAccount);
        progressBar = findViewById(R.id.progressBar);
        Forgot = findViewById(R.id.Forgot);

        btnContinue.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String email = Email.getText().toString().trim();

                if (TextUtils.isEmpty(email)) {
                    Toast.makeText(Signin_Activity.this, "Please enter email or phone", Toast.LENGTH_SHORT).show();
                    return;
                }

                progressBar.setVisibility(View.VISIBLE);

                Toast.makeText(Signin_Activity.this, "Signing in to Daraz.", Toast.LENGTH_SHORT).show();
                Intent intent = new Intent(Signin_Activity.this, HomeActivity.class);
                startActivity(intent);
                progressBar.setVisibility(View.GONE);
            }
        });
        btnCreateAccount.setOnClickListener(v -> Toast.makeText(Signin_Activity.this, "Create new account", Toast.LENGTH_SHORT).show());

        Forgot.setOnClickListener(v -> Toast.makeText(Signin_Activity.this, "Forgot password", Toast.LENGTH_SHORT).show());
    }
}

