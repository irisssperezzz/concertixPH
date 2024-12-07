package com.example.concertixadmin;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.concertixadmin.for_account.AccountDashboard;
import com.example.concertixadmin.for_event.EventDashboard;
import com.google.firebase.auth.FirebaseAuth;

public class MainDashboard extends AppCompatActivity {

    public ImageButton acc_button, event_button;
    public Button logout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.main_dashboard);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main_dashboard), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        acc_button = findViewById(R.id.account_manage);
        event_button = findViewById(R.id.event_manage);
        logout = findViewById(R.id.out_button);

        acc_button.setOnClickListener(v -> {
            Intent intent = new Intent(getApplicationContext(), AccountDashboard.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP);
            startActivity(intent);
        });

        event_button.setOnClickListener(v -> {
            Intent intent = new Intent(getApplicationContext(), EventDashboard.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP);
            startActivity(intent);
        });

        logout.setOnClickListener(v -> {
            FirebaseAuth.getInstance().signOut();
            Toast.makeText(MainDashboard.this, "Logged out.",
                    Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(getApplicationContext(), AdminLogin.class);
            startActivity(intent);
            finish();
        });

    }
}