package com.dbu.lifeline;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class FirstAidActivity extends AppCompatActivity {

    Button btnBleeding, btnBurns, btnFracture, btnCPR, btnFainting, btnSnakeBite, btnElectricShock, btnChoking;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_first_aid);

        btnBleeding = findViewById(R.id.btnBleeding);
        btnBurns = findViewById(R.id.btnBurns);
        btnFracture = findViewById(R.id.btnFracture);
        btnCPR = findViewById(R.id.btnCPR);
        btnFainting = findViewById(R.id.btnFainting);
        btnSnakeBite = findViewById(R.id.btnSnakeBite);
        btnElectricShock = findViewById(R.id.btnElectricShock);
        btnChoking = findViewById(R.id.btnChoking);

        btnBleeding.setOnClickListener(v -> openDetail("Bleeding"));
        btnBurns.setOnClickListener(v -> openDetail("Burns"));
        btnFracture.setOnClickListener(v -> openDetail("Fracture"));
        btnCPR.setOnClickListener(v -> openDetail("CPR"));
        btnFainting.setOnClickListener(v->openDetail( "Fainting"));
        btnSnakeBite.setOnClickListener(v->openDetail("Snake Bite"));
        btnElectricShock.setOnClickListener(v->openDetail( "Electric Shock"));
        btnChoking.setOnClickListener(v->openDetail("Choking"));
    }

    private void openDetail(String topic) {
        Intent intent = new Intent(this, FirstAidDetailActivity.class);
        intent.putExtra("topic", topic);
        startActivity(intent);
    }
}