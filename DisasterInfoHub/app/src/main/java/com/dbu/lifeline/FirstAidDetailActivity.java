package com.dbu.lifeline;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class FirstAidDetailActivity extends AppCompatActivity {

    TextView txtTitle, txtSteps;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_first_aid_detail);

        txtTitle = findViewById(R.id.txtTitle);
        txtSteps = findViewById(R.id.txtSteps);

        String topic = getIntent().getStringExtra("topic");

        if (topic != null) {
            txtTitle.setText(topic);
            txtSteps.setText(getSteps(topic));
        }
    }

    private String getSteps(String topic) {

        switch (topic) {

            case "Bleeding":
                return "✨ Stay calm and reassure the injured person.\n\n" +
                        "✨ Apply firm pressure using a clean cloth or bandage.\n\n" +
                        "✨ Raise the injured area above heart level if possible.\n\n" +
                        "✨ Do NOT remove deeply embedded objects.\n\n" +
                        "✨ If bleeding continues, apply more pressure.\n\n" +
                        "✨ Keep the person warm and still.\n\n" +
                        "✨ Get medical help immediately.";


            case "Burns":
                return "✨ Cool the burn under running clean water for 10–20 minutes.\n\n" +
                        "✨ Remove tight items like rings or watches.\n\n" +
                        "✨ Do NOT apply ice, butter, or toothpaste.\n\n" +
                        "✨ Do NOT burst blisters.\n\n" +
                        "✨ Cover the burn with a clean, non-stick cloth.\n\n" +
                        "✨ Seek medical help for severe burns.";


            case "Fracture":
                return  "✨ Do NOT move the injured area unnecessarily.\n\n" +
                        "✨ Support the limb using a splint or padding.\n\n" +
                        "✨ Apply ice wrapped in cloth to reduce swelling.\n\n" +
                        "✨ Do NOT try to realign the bone.\n\n" +
                        "✨ Keep the person comfortable and still.\n\n" +
                        "✨ Get medical help immediately.";


            case "CPR":
                return  "✨ Check for responsiveness and breathing.\n\n" +
                        "✨ Call emergency services immediately.\n\n" +
                        "✨ Place hands at the center of the chest.\n\n" +
                        "✨ Give 30 chest compressions (push hard and fast).\n\n" +
                        "✨ Give 2 rescue breaths if trained.\n\n" +
                        "✨ Continue until help arrives or the person responds.";

            case "Choking":
                return   "✨ Ask if the person can cough or speak.\n\n" +
                        "✨ Encourage coughing if airway is partially blocked.\n\n" +
                        "✨ If unable to breathe, stand behind them.\n\n" +
                        "✨ Perform abdominal thrusts (Heimlich maneuver).\n\n" +
                        "✨ Continue until the object is expelled.\n\n" +
                        "✨ Call emergency services if the person collapses.";

            case "Electric Shock":
                 return  "✨ Do NOT touch the person if they are still in contact with electricity.\n\n" +
                         "✨ Turn off the power source immediately.\n\n" +
                         "✨ Use a dry wooden or plastic object to separate them.\n\n" +
                         "✨ Check breathing and pulse.\n\n" +
                         "✨ Start CPR if unresponsive and trained.\n\n" +
                         "✨ Call emergency services immediately.\n\n" +
                         "✨ Keep the person warm and still.";



            case "Snake Bite":

                return   "✨ Keep the person calm and still.\n\n" +
                        "✨ Immobilize the bitten limb at heart level.\n\n" +
                        "✨ Remove rings, bangles, or tight clothing.\n\n" +
                        "✨ Do NOT cut the wound or suck venom.\n\n" +
                        "✨ Do NOT apply ice or chemicals.\n\n" +
                        "✨ Take the person to a hospital immediately.";

            case "Fainting":
              return  "✨ Lay the person flat on their back.\n\n" +
                      "✨ Raise legs slightly to improve blood flow.\n\n" +
                      "✨ Loosen tight clothing.\n\n" +
                      "✨ Ensure fresh air and keep the area quiet.\n\n" +
                      "✨ Do NOT give food or drink immediately.\n\n" +
                      "✨ Seek medical help if fainting repeats.";


            default:
                return "First aid information not available.";
        }
    }
}