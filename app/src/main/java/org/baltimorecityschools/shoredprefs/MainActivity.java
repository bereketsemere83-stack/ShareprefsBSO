package org.baltimorecityschools.shoredprefs;

import android.content.SharedPreferences;
import  android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;


import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;


public class MainActivity extends AppCompatActivity {
    SharedPreferences mySP;
    SharedPreferences.Editor mySpEditor;
    final String spFilename = "org.baltimorecityschools.shoredprefs.31a";
    int initialColorl;
    Button redBTN, greenBTN, blueBTN;
    LinearLayout mainScreen;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);


        setContentView(R.layout.activity_main);


        // 2. Initialize variables
        mainScreen = (LinearLayout) findViewById(R.id.mainScreen);
        redBTN = (Button) findViewById(R.id.redBTN);
        greenBTN = (Button) findViewById(R.id.greenBTN);
        blueBTN = (Button) findViewById(R.id.blueBTN);


        // initialize my share preferences object
        mySP = getSharedPreferences(spFilename, MODE_PRIVATE);
        mySpEditor = mySP.edit();

        // initialize initialColor
        initialColorl = mySP.getInt("COLOR", 0);

        // set background based on initial color
        if (initialColorl == R.id.redBTN) {
            mainScreen.setBackgroundColor(getColor(R.color.red));

        } else if (initialColorl == R.id.greenBTN) {
            mainScreen.setBackgroundColor(getColor(R.color.green ));

        } else if (initialColorl == R.id.blueBTN) {
            mainScreen.setBackgroundColor(getColor(R.color.blue));


        } else {
            mainScreen.setBackgroundColor(getColor(R.color.white));

        }


        redBTN.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mainScreen.setBackgroundColor(getColor(R.color.red));
                mySpEditor.putInt("COLOR", redBTN.getId());
                mySpEditor.apply();
            }
        });

        greenBTN.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mainScreen.setBackgroundColor(getColor(R.color.green));
                mySpEditor.putInt("COLOR", greenBTN.getId());
                mySpEditor.apply();
            }
        });

        blueBTN.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mainScreen.setBackgroundColor(getColor(R.color.blue));
                mySpEditor.putInt("COLOR", blueBTN.getId());
                mySpEditor.apply();
            }
        });


    }
}
