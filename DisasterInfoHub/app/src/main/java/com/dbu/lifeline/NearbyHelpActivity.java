package com.dbu.lifeline;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.location.Location;
import android.net.Uri;
import android.os.Bundle;
import android.os.Looper;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationCallback;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationResult;
import com.google.android.gms.location.LocationServices;

public class NearbyHelpActivity extends AppCompatActivity {

    private static final int LOCATION_REQUEST_CODE = 101;

    FusedLocationProviderClient fusedLocationClient;

    Button btnHospital, btnPolice, btnGasStation, btnHotels, btnShopping;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_nearby_help);

        fusedLocationClient = LocationServices.getFusedLocationProviderClient(this);

        // Permission check
        if (ContextCompat.checkSelfPermission(
                this,
                Manifest.permission.ACCESS_FINE_LOCATION
        ) != PackageManager.PERMISSION_GRANTED) {

            ActivityCompat.requestPermissions(
                    this,
                    new String[]{Manifest.permission.ACCESS_FINE_LOCATION},
                    LOCATION_REQUEST_CODE
            );
        }

        // Bind buttons
        btnHospital = findViewById(R.id.btnHospital);
        btnPolice = findViewById(R.id.btnPolice);
        btnGasStation = findViewById(R.id.btnGasStation);
        btnHotels = findViewById(R.id.btnHotels);
        btnShopping = findViewById(R.id.btnShopping);

        // Click listeners
        btnHospital.setOnClickListener(v -> openMapWithLocation("hospital"));
        btnPolice.setOnClickListener(v -> openMapWithLocation("police station"));
        btnGasStation.setOnClickListener(v -> openMapWithLocation("gas station"));
        btnHotels.setOnClickListener(v -> openMapWithLocation("hotel"));
        btnShopping.setOnClickListener(v -> openMapWithLocation("shopping mall"));
    }

    @Override
    public void onRequestPermissionsResult(
            int requestCode,
            String[] permissions,
            int[] grantResults
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);

        if (requestCode == LOCATION_REQUEST_CODE) {
            if (grantResults.length > 0
                    && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                Toast.makeText(this, "Location permission granted", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Location permission denied", Toast.LENGTH_SHORT).show();
            }
        }
    }

    private void openMapWithLocation(String place) {

        if (ActivityCompat.checkSelfPermission(
                this,
                Manifest.permission.ACCESS_FINE_LOCATION
        ) != PackageManager.PERMISSION_GRANTED) {
            Toast.makeText(this, "Location permission not granted", Toast.LENGTH_SHORT).show();
            return;
        }

        fusedLocationClient.getLastLocation()
                .addOnSuccessListener(location -> {
                    if (location != null) {
                        openGoogleMap(location, place);
                    } else {
                        requestNewLocation(place);
                    }
                });
    }

    private void requestNewLocation(String place) {

        LocationRequest request = LocationRequest.create();
        request.setPriority(LocationRequest.PRIORITY_HIGH_ACCURACY);
        request.setInterval(1000);
        request.setFastestInterval(500);
        request.setNumUpdates(1);

        if (ActivityCompat.checkSelfPermission(
                this,
                Manifest.permission.ACCESS_FINE_LOCATION
        ) != PackageManager.PERMISSION_GRANTED) {
            return;
        }

        fusedLocationClient.requestLocationUpdates(
                request,
                new LocationCallback() {
                    @Override
                    public void onLocationResult(LocationResult locationResult) {
                        fusedLocationClient.removeLocationUpdates(this);

                        if (locationResult != null && locationResult.getLastLocation() != null) {
                            openGoogleMap(locationResult.getLastLocation(), place);
                        } else {
                            Toast.makeText(
                                    NearbyHelpActivity.this,
                                    "Unable to get location. Move to open area.",
                                    Toast.LENGTH_LONG
                            ).show();
                        }
                    }
                },
                Looper.getMainLooper()
        );
    }

    private void openGoogleMap(Location location, String place) {
        double lat = location.getLatitude();
        double lng = location.getLongitude();

        Uri uri = Uri.parse("geo:" + lat + "," + lng + "?q=" + place);
        Intent intent = new Intent(Intent.ACTION_VIEW, uri);
        intent.setPackage("com.google.android.apps.maps");
        startActivity(intent);
    }
}
