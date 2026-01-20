package com.dbu.lifeline;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    Button btnDisasterGuide, btnFirstAid, btnNearbyHelp, btnEmergencyContacts;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Bind buttons
        btnDisasterGuide = findViewById(R.id.btnDisasterGuide);
        btnFirstAid = findViewById(R.id.btnFirstAid);
        btnNearbyHelp = findViewById(R.id.btnNearbyHelp);
        btnEmergencyContacts = findViewById(R.id.btnEmergencyContacts);

        // Disaster Guide
        btnDisasterGuide.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, DisasterGuideActivity.class);
            startActivity(intent);
        });

        // Nearby Help
        btnNearbyHelp.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, NearbyHelpActivity.class);
            startActivity(intent);
        });

        // First Aid
        btnFirstAid.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, FirstAidActivity.class);
            startActivity(intent);
        });

        // Emergency Contacts
        btnEmergencyContacts.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, EmergencyContactsActivity.class);
            startActivity(intent);
        });
    }
}
