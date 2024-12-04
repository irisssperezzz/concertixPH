
	 
	/*
	 *	This content is generated from the API File Info.
	 *	(Alt+Shift+Ctrl+I).
	 *
	 *	@desc 		
	 *	@file 		login
	 *	@date 		Tuesday 03rd of December 2024 01:03:25 AM
	 *	@title 		UI
	 *	@author 	
	 *	@keywords 	
	 *	@generator 	Export Kit v1.3.figma
	 *
	 */


	package com.example.concertixph;

	import android.app.Activity;
	import android.content.Intent;
	import android.os.Bundle;
	import android.text.TextUtils;
	import android.view.View;
	import android.widget.Button;
	import android.widget.EditText;
	import android.widget.TextView;
	import android.widget.Toast;

	import androidx.annotation.NonNull;

	import com.google.android.gms.tasks.OnCompleteListener;
	import com.google.android.gms.tasks.Task;
	import com.google.firebase.auth.AuthResult;
	import com.google.firebase.auth.FirebaseAuth;

	public class login_activity extends Activity {

		private FirebaseAuth mAuth;
		private EditText editTextEmail, editTextPassword;
		private Button loginButton;
		private TextView registerNow, forgotPassword;

		@Override
		protected void onCreate(Bundle savedInstanceState) {
			super.onCreate(savedInstanceState);
			setContentView(R.layout.login);
			mAuth = FirebaseAuth.getInstance();
			editTextEmail = findViewById(R.id.login_email);
			editTextPassword = findViewById(R.id.login_password);
			loginButton = findViewById(R.id.login_button);
			registerNow = findViewById(R.id.registerNow);
			forgotPassword = findViewById(R.id.forgotPassword);

			loginButton.setOnClickListener(new View.OnClickListener() {
				@Override
				public void onClick(View v) {
					String email = editTextEmail.getText().toString().trim();
					String password = editTextPassword.getText().toString().trim();

					if (TextUtils.isEmpty(email)) {
						Toast.makeText(login_activity.this, "Please enter email", Toast.LENGTH_SHORT).show();
						return;
					}

					if (TextUtils.isEmpty(password)) {
						Toast.makeText(login_activity.this, "Please enter password", Toast.LENGTH_SHORT).show();
						return;
					}

					mAuth.signInWithEmailAndPassword(email, password)
							.addOnCompleteListener(new OnCompleteListener<AuthResult>() {
								@Override
								public void onComplete(@NonNull Task<AuthResult> task) {
									if (task.isSuccessful()) {
										Toast.makeText(login_activity.this, "Login Successful", Toast.LENGTH_SHORT).show();
										// Redirect to the next activity after successful login
										startActivity(new Intent(login_activity.this, NextActivity.class));
										finish();
									} else {
										Toast.makeText(login_activity.this, "Authentication Failed", Toast.LENGTH_SHORT).show();
									}
								}
							});
				}
			});

			//For Register
			registerNow.setOnClickListener(new View.OnClickListener() {
				@Override
				public void onClick(View v) {
					startActivity(new Intent(login_activity.this, Register.class));
					finish();
				}
			});

			//For forgot password
			forgotPassword.setOnClickListener(new View.OnClickListener() {
				@Override
				public void onClick(View v) {
					Toast.makeText(login_activity.this, "Forgot Password clicked", Toast.LENGTH_SHORT).show();
				}
			});
		}
	}
	