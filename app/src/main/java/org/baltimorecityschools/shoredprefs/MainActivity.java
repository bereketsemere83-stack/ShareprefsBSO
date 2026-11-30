package org.baltimorecityschools.shoredprefs;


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
    Button redBTN, greenBTN, blueBTN;
    LinearLayout mainLayout;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);


        setContentView(R.layout.activity_main);


        // 2. Initialize variables
        mainLayout = (LinearLayout) findViewById(R.id.mainLayout);
        redBTN = (Button) findViewById(R.id.redBTN);
        greenBTN = (Button) findViewById(R.id.greenBTN);
        blueBTN = (Button) findViewById(R.id.blueBTN);


        redBTN.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mainLayout.setBackgroundColor(getColor(R.color.red));
            }
        });

        greenBTN.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mainLayout.setBackgroundColor(getColor(R.color.green));
            }
        });

        blueBTN.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mainLayout.setBackgroundColor(getColor(R.color.blue));
            }
        });

        mainLayout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mainLayout.setBackgroundColor(getColor(R.color.gray));
            }
        });
    }
}
