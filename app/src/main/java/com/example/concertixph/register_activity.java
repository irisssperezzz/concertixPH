package com.example.concertixph;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.material.textfield.TextInputEditText;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.HashMap;
import java.util.Map;

public class register_activity extends AppCompatActivity {
    private TextInputEditText editFirstName, editLastName, editUsername, editPassword, editConfirmPassword,
    editEmailAddress, editCountry, editPhoneNumber, editRegion, editCity;

     Button buttonCreateAccount;
    FirebaseAuth mAuth;
     TextView textView;

    FirebaseFirestore fstore;

    @Override
    public void onStart() {
        super.onStart();
        FirebaseUser currentUser = mAuth.getCurrentUser();
        if(currentUser != null){
            Intent intent = new Intent(getApplicationContext(), NextActivity.class); //NextActivity refers to HomePage
            startActivity(intent);
            finish();

        }
    }






    @SuppressLint({"WrongViewCast", "MissingInflatedId"})
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);
        mAuth= FirebaseAuth.getInstance();
        fstore = FirebaseFirestore.getInstance();
        editFirstName = findViewById(R.id.firstname); // initialize firstname
        editLastName = findViewById(R.id.lastname);// initialize lastname
        editUsername = findViewById(R.id.username);
        editPassword = findViewById(R.id.password);
        editConfirmPassword = findViewById(R.id.confirmPassword);
        editEmailAddress = findViewById(R.id.login_email);
        editCountry = findViewById(R.id.country);
        editPhoneNumber = findViewById(R.id.phoneNumber);
        editRegion = findViewById(R.id.region);
        editCity = findViewById(R.id.city);
        buttonCreateAccount = findViewById(R.id.register_btn);

        /*
        textView = findViewById(R.id.SignUpNow);

        textView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getApplicationContext(), login_activity.class);
                startActivity(intent);
                finish();
            }
        });
         */


        buttonCreateAccount.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String firstName, lastName, userName, password, confirmPassword, emailAddress, country, phoneNumber, region, city;
                firstName = editFirstName.getText().toString();
                lastName = editLastName.getText().toString();
                userName = editUsername.getText().toString();
                password = editPassword.getText().toString();
                confirmPassword = editConfirmPassword.getText().toString();
                emailAddress = editEmailAddress.getText().toString();
                country = editCountry.getText().toString();
                phoneNumber = editPhoneNumber.getText().toString();
                region = editRegion.getText().toString();
                city = editCity.getText().toString();


                if (TextUtils.isEmpty(firstName)){
                    Toast.makeText(register_activity.this, "Enter FirstName", Toast.LENGTH_SHORT).show();
                    return;
                }


                if (TextUtils.isEmpty(lastName)){
                    Toast.makeText(register_activity.this, "Enter LastName", Toast.LENGTH_SHORT).show();
                    return;
                }

                if (TextUtils.isEmpty(userName)){
                    Toast.makeText(register_activity.this, "Enter Username", Toast.LENGTH_SHORT).show();
                    return;
                }

                if (TextUtils.isEmpty(password)){
                    Toast.makeText(register_activity.this, "Enter Password", Toast.LENGTH_SHORT).show();
                    return;
                }

                if (TextUtils.isEmpty(confirmPassword)){
                    Toast.makeText(register_activity.this, "Enter Confirm Password", Toast.LENGTH_SHORT).show();
                    return;
                }

                if (!password.equals(confirmPassword)){
                    Toast.makeText(register_activity.this, "The password is incorrect", Toast.LENGTH_SHORT).show();
                    return;
                }
                if (TextUtils.isEmpty(emailAddress)){
                    Toast.makeText(register_activity.this, "Enter Email Address", Toast.LENGTH_SHORT).show();
                    return;
                }

                if (TextUtils.isEmpty(country)){
                    Toast.makeText(register_activity.this, "Enter Country Name", Toast.LENGTH_SHORT).show();
                    return;
                }

                if (TextUtils.isEmpty(phoneNumber)){
                    Toast.makeText(register_activity.this, "Enter Phone Number", Toast.LENGTH_SHORT).show();
                    return;
                }

                if (TextUtils.isEmpty(region)){
                    Toast.makeText(register_activity.this, "Enter Region", Toast.LENGTH_SHORT).show();
                    return;
                }

                if (TextUtils.isEmpty(city)){
                    Toast.makeText(register_activity.this, "Enter City name", Toast.LENGTH_SHORT).show();
                    return;
                }


                mAuth.createUserWithEmailAndPassword(emailAddress, password).addOnCompleteListener( new OnCompleteListener<AuthResult>() {
                    @Override
                    public void onComplete(@NonNull Task<AuthResult> task) {

                        if (task.isSuccessful()) {
                            Toast.makeText(register_activity.this, "Account created successfully",
                                    Toast.LENGTH_SHORT).show();

                            FirebaseUser user = mAuth.getCurrentUser();
                            String userId = user.getUid();

                            Map<String,Object> userInfo = new HashMap<>();
                            userInfo.put("First Name" , firstName);
                            userInfo.put("Last Name", lastName);
                            userInfo.put("Username" , userName);
                            userInfo.put("Email Address", emailAddress);
                            userInfo.put("Country" , country);
                            userInfo.put("Phone Number", phoneNumber);
                            userInfo.put("Region" , region);
                            userInfo.put("City", city);

                            fstore.collection("Users").document(userId).set(userInfo).addOnSuccessListener(aVoid -> {
                                // This block runs if the data is successfully written
                                Toast.makeText(register_activity.this, "User data saved", Toast.LENGTH_SHORT).show();
                                startActivity(new Intent(register_activity.this, NextActivity.class)); // Replace with actual activity
                                finish();
                            });

                        } else {
                            Toast.makeText(register_activity.this, "Authentication failed.",
                                    Toast.LENGTH_SHORT).show();

                        }
                    }
                });







            }

        });


    }


}