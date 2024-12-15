package com.example.concertixadmin.for_account;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.concertixadmin.MainDashboard;
import com.example.concertixadmin.R;
import com.example.concertixadmin.UserReservation;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.auth.User;

public class UpdateDeleteUser extends AppCompatActivity {

    private EditText firstname_edit, lastname_edit, email_edit, pass_edit;
    private String firstname, lastname, email, pass;
    private FirebaseFirestore data;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_update_delete_user);

        UserReference users = getIntent().getSerializableExtra("users", UserReference.class);

        data = FirebaseFirestore.getInstance();

        firstname_edit = findViewById(R.id.input_fname);
        lastname_edit = findViewById(R.id.input_lname);
        email_edit = findViewById(R.id.input_email);
        pass_edit = findViewById(R.id.input_pass);

        Button confirmation = findViewById(R.id.button_check_reservations);
        Button update = findViewById(R.id.button_update);
        Button delete = findViewById(R.id.button_delete);

        firstname_edit.setText(users.getFirstName());
        lastname_edit.setText(users.getLastName());
        email_edit.setText(users.getEmail());
        pass_edit.setText(users.getPassword());

        confirmation.setOnClickListener(view -> {
            Intent intent = new Intent(UpdateDeleteUser.this, UserReservation.class);
            intent.putExtra("users", users);
            startActivity(intent);
        });

        update.setOnClickListener(v -> {
            firstname = firstname_edit.getText().toString();
            lastname = lastname_edit.getText().toString();
            email = email_edit.getText().toString();
            pass = pass_edit.getText().toString();

            if (TextUtils.isEmpty(firstname)){
                firstname_edit.setError("Complete the fields");
            } else if (TextUtils.isEmpty(lastname)) {
                lastname_edit.setError("Complete the fields");
            } else if (TextUtils.isEmpty(email)) {
                email_edit.setError("Complete the fields");
            } else if (TextUtils.isEmpty(pass)) {
                pass_edit.setError("Complete the fields");
            }else{
                updateUserAccount(users, firstname, lastname, email, pass);
            }

        });

        delete.setOnClickListener(view -> {
            deleteUser(users);
        });

    }

    private void deleteUser(UserReference users) {

        data.collection("users").document(users.getId()).delete()
                .addOnCompleteListener(new OnCompleteListener<Void>() {
                    @Override
                    public void onComplete(@NonNull Task<Void> task) {
                        if (task.isSuccessful()){
                            Toast.makeText(UpdateDeleteUser.this, "User permanently deleted", Toast.LENGTH_SHORT).show();
                            Intent intent = new Intent(UpdateDeleteUser.this, MainDashboard.class);
                            startActivity(intent);
                            finish();
                        }else{
                            Toast.makeText(UpdateDeleteUser.this, "Failed to delete user", Toast.LENGTH_SHORT).show();
                        }
                    }
                });
    }

    private void updateUserAccount(UserReference users, String firstname, String lastname, String email, String pass) {

        UserReference updated_user = new UserReference(firstname, lastname, email, pass);

        data.collection("users").document(users.getId()).set(updated_user)
                .addOnSuccessListener(unused -> {
                    Toast.makeText(UpdateDeleteUser.this, "User updated", Toast.LENGTH_SHORT).show();
                    Intent intent = new Intent(UpdateDeleteUser.this, MainDashboard.class);
                    startActivity(intent);
                }).addOnFailureListener(e -> {
                    Toast.makeText(UpdateDeleteUser.this, "Failed to update credentials", Toast.LENGTH_SHORT).show();
                });

    }
}