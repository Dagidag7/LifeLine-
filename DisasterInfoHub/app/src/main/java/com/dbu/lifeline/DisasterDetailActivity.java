package com.dbu.lifeline;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class DisasterDetailActivity extends AppCompatActivity {

    TextView txtTitle, txtDetails;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_disaster_detail);

        txtTitle = findViewById(R.id.txtTitle);
        txtDetails = findViewById(R.id.txtDetails);

        String disaster = getIntent().getStringExtra("disaster");

        if (disaster != null) {
            txtTitle.setText(disaster);
            txtDetails.setText(getSafetySteps(disaster));
        }
    }

    private String getSafetySteps(String disaster) {

        switch (disaster) {

            case "Earthquake":
                return  "✨ Stay calm and do not panic\n\n"+
                        "✨  Drop to the ground to prevent falling\n\n" +
                        "✨ Take cover under a sturdy table or desk\n\n" +
                        "✨ Hold on until the shaking stops\n\n" +
                        "✨ Stay away from windows, glass, and heavy objects\n\n" +
                        "✨ Do NOT use elevators\n\n" +
                        "✨ If outdoors, move to an open area away from buildings and power lines\n\n" +
                        "✨After shaking stops, check for injuries and gas leaks\n\n" +
                        "✨Follow emergency instructions from authorities";

            case "Flood":
                return "✨Move immediately to higher ground\n\n" +
                        "✨Avoid walking or driving in flood water\n\n" +
                        "✨Turn off electricity and gas if safe to do so\n\n" +
                        "✨Drink clean water or boiled water\n\n"+
                        "✨Keep emergency supplies ready\n\n"  +
                        "✨Listen to weather alerts and evacuation orders";

            case "Fire":
                return "✨Stay low to avoid smoke inhalation\n\n" +
                        "✨Use stairs, not elevators\n\n" +
                        "✨If clothes catch fire: Stop, Drop, and Roll if clothes catch fire\n\n" +
                        "✨Do not re-enter the building\n\n"+
                        "✨ Close doors behind you to slow fire spread\n\n" +
                        "✨Call emergency services once safe";

            case "Cyclone":
                return "✨ Stay indoors and away from windows\n\n" +
                        "✨secure doors, loose objects and windows\n\n" +
                        "✨Keep emergency kit, torch and phone ready\n\n" +
                        "✨ Avoid coastal areas\n\n" +
                        "✨Do not go outside during the storm\n\n" +
                        "✨ Follow official warnings and evacuation orders";
            case "Tsunami":
                return
                        "✨ Move inland to higher ground or inland\n\n" +
                                "✨ Stay away from beaches and coastal areas\n\n" +
                                "✨ Do not return until authorities say safe\n\n" +
                                " ✨ Do not wait to see the wave\n\n" +
                                "✨ Follow evacuation routes\n\n" +
                                "✨Stay alert for aftershocks\n\n" +
                                "✨ Listen to alerts";

            case "Landslide":
                return
                        "✨ Move away from the landslide area immediately\n\n" +
                                "✨ Avoid river valleys and steep slopes\n\n" +
                                "✨ Watch for falling debris and rocks\n\n" +
                                "✨Listen for unusual sounds like cracking trees\n\n" +
                                 "✨Report broken gas or power lines\n\n" +
                                 "✨Follow evacuation instructions\n\n"+
                                "✨ Report broken utilities";

            case "Heatwave":
                return
                        "✨ Drink plenty of water frequently, even if not thirsty\n\n" +
                                "✨Avoid outdoor activity during peak heat\n\n" +
                                "✨ Wear light, loose clothing\n\n" +
                                "✨ Stay in shaded or cool areas\n\n" +
                                "✨  Seek medical help for dizziness or heat exhaustion\n\n"+
                                "✨Check on elderly people and children";

            case "Lightning":
                return
                        "✨ Stay indoors during thunderstorms\n\n" +
                                "✨ Avoid trees, metal objects and open fields\n\n" +
                                "✨Do not use wired electronics devices\n\n" +
                                "✨Seek shelter immediately if caught outside\n\n"+
                                "✨ Wait 30 minutes after last thunder";
            default:
                return "Safety instructions not available.";
        }
    }
}