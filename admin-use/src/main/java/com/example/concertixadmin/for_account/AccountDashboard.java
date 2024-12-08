package com.example.concertixadmin.for_account;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.concertixadmin.MainDashboard;
import com.example.concertixadmin.R;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.ArrayList;
import java.util.List;

public class AccountDashboard extends AppCompatActivity {

    private ArrayList<UserReference> user_ref;
    private UserAdapter userAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.account_dashboard);

        // initialize the variables
        RecyclerView users = findViewById(R.id.recycle_users_viewer);
        FirebaseFirestore data = FirebaseFirestore.getInstance();

        // new arraylist
        user_ref = new ArrayList<>();
        users.setHasFixedSize(true);
        users.setLayoutManager(new LinearLayoutManager(this));

        // add arraylist to the recycler view adapter class
        userAdapter = new UserAdapter(user_ref, this);

        // set the adapter to the recycler viewer
        users.setAdapter(userAdapter);

        /*
         * Retrieving data from the FireStore
         * */
        data.collection("users").get()
                .addOnSuccessListener(queryDocumentSnapshots -> {
                    if (!queryDocumentSnapshots.isEmpty()) {
                        List<DocumentSnapshot> list = queryDocumentSnapshots.getDocuments();

                        for (DocumentSnapshot dsnaps : list) {
                            // passing the list unto the object class
                            UserReference user_acc = dsnaps.toObject(UserReference.class);

                            /*
                            * pass the document id inside the modal class (UserReference)
                            * or known as a reference class
                            *
                            * sets the document id with the dsnaps.getId() method
                            * */
                            user_acc.setId(dsnaps.getId());

                            /*
                            * pass this object class inside the arraylist
                            * which is created for the recycler view
                            * */
                            user_ref.add(user_acc);
                        }
                        userAdapter.notifyDataSetChanged();
                    } else {
                        Toast.makeText(AccountDashboard.this, "Data Missing", Toast.LENGTH_SHORT).show();
                    }
                })
                .addOnFailureListener(e -> Toast.makeText(AccountDashboard.this, "Failed to fetch Data Online", Toast.LENGTH_SHORT).show());


    }
}