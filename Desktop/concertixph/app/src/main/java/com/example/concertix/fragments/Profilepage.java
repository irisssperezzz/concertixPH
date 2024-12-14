package com.example.concertix.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.fragment.app.Fragment;

import com.example.concertix.R;
import com.example.concertix.activities.LoginActivity;
import com.example.concertix.activities.SignupActivity;
import com.example.concertix.models.UserModel;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.Query;
import com.google.firebase.database.ValueEventListener;
import com.google.firebase.firestore.FirebaseFirestore;

public class Profilepage extends Fragment {

    // Tag for logging purposes
    private static final String TAG = "Profilepage";
    private TextView firstName, lastName, emailAddress, password;
    Button logoutButton;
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
        logoutButton = view.findViewById(R.id.signout_btn);

        // Initialize Firestore and FirebaseAuth instances
        db = FirebaseFirestore.getInstance();
        auth = FirebaseAuth.getInstance();

        logoutButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                auth.signOut();

                // Redirect to LoginActivity
                Intent intent = new Intent(getActivity(), LoginActivity.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK); // Clear the back stack
                startActivity(intent);
                getActivity().finish();
            }
        });

        getUserData();

        return view;
    }

    private void getUserData() {
        // Get the currently logged-in user
        FirebaseUser currentUser = auth.getCurrentUser();

        if (currentUser != null) {
            String userId = currentUser.getUid(); // Get the user's unique ID

            // Query Firestore for this user's data
            db.collection("users")
                    .document(userId)
                    .get()
                    .addOnCompleteListener(task -> {
                        if (task.isSuccessful() && task.getResult().exists()) {
                            // Map Firestore document to UserModel
                            UserModel user = task.getResult().toObject(UserModel.class);

                            if (user != null) {
                                // Update UI with the retrieved user data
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

        // Update the UI with the data from UserModel
        emailAddress.setText(user.getEmail() != null ? user.getEmail() : "N/A");
        firstName.setText(user.getFirstName() != null ? user.getFirstName() : "N/A");
        lastName.setText(user.getLastName() != null ? user.getLastName() : "N/A");
        password.setText(user.getPassword() != null ? user.getPassword() : "N/A");
    }
}