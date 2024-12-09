package com.example.concertix;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class SignupActivity extends AppCompatActivity {

    EditText firstNameEditText, lastNameEditText, emailEditText, passwordEditText;
    Button loginButton, signUpButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN, WindowManager.LayoutParams.FLAG_FULLSCREEN);
        getSupportActionBar().hide();
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_signup);

        firstNameEditText = findViewById(R.id.signup_firstname);
        lastNameEditText = findViewById(R.id.signup_lastName);
        emailEditText = findViewById(R.id.signup_emailaddress);
        passwordEditText = findViewById(R.id.signup_password);
        loginButton = findViewById(R.id.signup_login);
        signUpButton = findViewById(R.id.signup_btn);

        signUpButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String firstName = firstNameEditText.getText().toString();
                String lastName = lastNameEditText.getText().toString();
                String email = emailEditText.getText().toString();
                String password = passwordEditText.getText().toString();

                if (firstName.isEmpty()) firstNameEditText.setError("First name cannot be empty");
                else if (lastName.isEmpty()) lastNameEditText.setError("Last name cannot be empty");
                else if (email.isEmpty()) emailEditText.setError("Email cannot be empty");
                else if (password.isEmpty()) passwordEditText.setError("Password cannot be empty");
            }
        });

        loginButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(SignupActivity.this, LoginActivity.class);
                startActivity(intent);
            }
        });

    }
}