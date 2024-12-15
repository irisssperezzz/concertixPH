package com.example.concertix.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;

import androidx.fragment.app.Fragment;

import com.example.concertix.R;
import com.example.concertix.activities.LoginActivity;
import com.example.concertix.models.UserModel;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.FirebaseFirestore;

public class Profilepage extends Fragment {

    // Tag for logging purposes
    private static final String TAG = "Profilepage";
    private EditText firstName, lastName, emailAddress, password;
    private Button saveChangesButton, logoutButton;
    private FirebaseFirestore db;
    private FirebaseAuth auth;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_profilepage, container, false);

        emailAddress = view.findViewById(R.id.profile_emailadd);
        firstName = view.findViewById(R.id.profile_firstname);
        lastName = view.findViewById(R.id.profile_lastname);
        password = view.findViewById(R.id.profile_password);
        saveChangesButton = view.findViewById(R.id.profile_save_changes_btn);
        logoutButton = view.findViewById(R.id.signout_btn);

        // Initialize Firestore and FirebaseAuth instances
        db = FirebaseFirestore.getInstance();
        auth = FirebaseAuth.getInstance();

        saveChangesButton.setOnClickListener(v -> updateUserData());

        logoutButton.setOnClickListener(v -> {
            auth.signOut();
            Intent intent = new Intent(getActivity(), LoginActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK); // Clear the back stack
            startActivity(intent);
            getActivity().finish();
        });

        getUserData();

        return view;
    }

    private void getUserData() {
        FirebaseUser currentUser = auth.getCurrentUser();

        if (currentUser != null) {
            String userId = currentUser.getUid(); // Get the user's unique ID

            db.collection("users")
                    .document(userId)
                    .get()
                    .addOnCompleteListener(task -> {
                        if (task.isSuccessful() && task.getResult().exists()) {
                            UserModel user = task.getResult().toObject(UserModel.class);

                            if (user != null) {
                                updateUI(user);
                            } else {
                                Log.d(TAG, "User data is null.");
                            }
                        } else {
                            Log.d(TAG, "Error or no such document.", task.getException());
                        }
                    });
        } else {
            Log.d(TAG, "No user is logged in.");
        }
    }

    private void updateUI(UserModel user) {
        emailAddress.setText(user.getEmail() != null ? user.getEmail() : "N/A");
        firstName.setText(user.getFirstName() != null ? user.getFirstName() : "N/A");
        lastName.setText(user.getLastName() != null ? user.getLastName() : "N/A");
        password.setText(user.getPassword() != null ? user.getPassword() : "N/A");
    }

    private void updateUserData() {
        FirebaseUser currentUser = auth.getCurrentUser();

        if (currentUser != null) {
            String userId = currentUser.getUid(); // Get the user's unique ID

            UserModel updatedUser = new UserModel();
            updatedUser.setFirstName(firstName.getText().toString());
            updatedUser.setLastName(lastName.getText().toString());
            updatedUser.setemail(emailAddress.getText().toString());
            updatedUser.setPassword(password.getText().toString());

            db.collection("users")
                    .document(userId)
                    .set(updatedUser)
                    .addOnCompleteListener(task -> {
                        if (task.isSuccessful()) {
                            Log.d(TAG, "User data updated successfully.");
                        }
                    });
        }
    }
}