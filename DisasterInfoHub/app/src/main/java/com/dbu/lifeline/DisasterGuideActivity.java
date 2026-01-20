package com.dbu.lifeline;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class DisasterGuideActivity extends AppCompatActivity {

    Button btnEarthquake, btnFlood, btnFire, btnCyclone;
    Button btnLandslide, btnTsunami, btnHeatwave, btnLightning;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_disaster_guide);

        btnEarthquake = findViewById(R.id.btnEarthquake);
        btnFlood = findViewById(R.id.btnFlood);
        btnFire = findViewById(R.id.btnFire);
        btnCyclone = findViewById(R.id.btnCyclone);

        btnLandslide = findViewById(R.id.btnLandslide);
        btnTsunami = findViewById(R.id.btnTsunami);
        btnHeatwave = findViewById(R.id.btnHeatwave);
        btnLightning = findViewById(R.id.btnLightning);

        btnEarthquake.setOnClickListener(v -> openDetails("Earthquake"));
        btnFlood.setOnClickListener(v -> openDetails("Flood"));
        btnFire.setOnClickListener(v -> openDetails("Fire"));
        btnCyclone.setOnClickListener(v -> openDetails("Cyclone"));

        btnLandslide.setOnClickListener(v -> openDetails("Landslide"));
        btnTsunami.setOnClickListener(v -> openDetails("Tsunami"));
        btnHeatwave.setOnClickListener(v -> openDetails("Heatwave"));
        btnLightning.setOnClickListener(v -> openDetails("Lightning"));
    }

    private void openDetails(String disasterName) {
        Intent intent = new Intent(this, DisasterDetailActivity.class);
        intent.putExtra("disaster", disasterName);
        startActivity(intent);
    }
}
