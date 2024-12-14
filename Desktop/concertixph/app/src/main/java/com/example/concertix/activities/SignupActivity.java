package com.example.concertix.activities;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.example.concertix.R;
import com.example.concertix.activities.LoginActivity;
import com.example.concertix.activities.MainActivity;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.HashMap;
import java.util.Map;

public class SignupActivity extends AppCompatActivity {

    FirebaseAuth mAuth;
    FirebaseFirestore db;
    FirebaseUser firebaseUser;
    EditText firstNameEditText, lastNameEditText, emailEditText, passwordEditText;
    Button loginButton, signUpButton;
    String userId;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN, WindowManager.LayoutParams.FLAG_FULLSCREEN);
        getSupportActionBar().hide();
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_signup);
        firebaseUser = FirebaseAuth.getInstance().getCurrentUser();

        mAuth = FirebaseAuth.getInstance();
        db = FirebaseFirestore.getInstance();

        firstNameEditText = findViewById(R.id.signup_firstname);
        lastNameEditText = findViewById(R.id.signup_lastName);
        emailEditText = findViewById(R.id.signup_emailaddress);
        passwordEditText = findViewById(R.id.signup_password);
        loginButton = findViewById(R.id.signup_login);
        signUpButton = findViewById(R.id.signup_btn);

        signUpButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String firstName = firstNameEditText.getText().toString().trim();
                String lastName = lastNameEditText.getText().toString().trim();
                String email = emailEditText.getText().toString().trim();
                String password = passwordEditText.getText().toString().trim();

                if (firstName.isEmpty()) firstNameEditText.setError("First name cannot be empty");
                else if (lastName.isEmpty()) lastNameEditText.setError("Last name cannot be empty");
                else if (email.isEmpty()) emailEditText.setError("Email cannot be empty");
                else if (password.isEmpty()) passwordEditText.setError("Password cannot be empty");

                mAuth.createUserWithEmailAndPassword(email, password)
                        .addOnCompleteListener(new OnCompleteListener<AuthResult>() {
                            @Override
                            public void onComplete(@NonNull Task<AuthResult> task) {
                                if (task.isSuccessful()) {
                                    Toast.makeText(SignupActivity.this, "Account Created", Toast.LENGTH_SHORT).show();
                                    userId = mAuth.getCurrentUser().getUid();
                                    DocumentReference documentReference = db.collection("users").document(userId);
                                    Map<String, Object> userInfo = new HashMap<>();
                                    userInfo.put("firstName", firstName);
                                    userInfo.put("lastName", lastName);
                                    userInfo.put("email", email);
                                    userInfo.put("password", password);
                                    documentReference.set(userInfo).addOnSuccessListener(new OnSuccessListener<Void>() {
                                        @Override
                                        public void onSuccess(Void unused) {
                                            Toast.makeText(SignupActivity.this, "User Information is saved", Toast.LENGTH_SHORT).show();
                                            Log.d("SignupActivity", "User Information is saved");
                                        }

                                    });
                                    // Redirect to the next activity after successful login
                                    startActivity(new Intent(SignupActivity.this, LoginActivity.class));
                                    finish();
                                } else {
                                    Toast.makeText(SignupActivity.this, "Authentication Failed", Toast.LENGTH_SHORT).show();
                                }
                            }
                        });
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