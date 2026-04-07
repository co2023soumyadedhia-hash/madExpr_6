package com.example.mad_6;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    CheckBox cbReading, cbGaming, cbTraveling, cbSports;
    Button btnShow;
    TextView result;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        cbReading = findViewById(R.id.cbReading);
        cbGaming = findViewById(R.id.cbGaming);
        cbTraveling = findViewById(R.id.cbTraveling);
        cbSports = findViewById(R.id.cbSports);

        btnShow = findViewById(R.id.btnShow);
        result = findViewById(R.id.result);

        btnShow.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String selected = "Selected Hobbies:\n";

                if (cbReading.isChecked()) {
                    selected += "• Reading\n";
                }
                if (cbGaming.isChecked()) {
                    selected += "• Gaming\n";
                }
                if (cbTraveling.isChecked()) {
                    selected += "• Traveling\n";
                }
                if (cbSports.isChecked()) {
                    selected += "• Sports\n";
                }

                if (selected.equals("Selected Hobbies:\n")) {
                    selected += "None";
                }

                result.setText(selected);
            }
        });
    }
}