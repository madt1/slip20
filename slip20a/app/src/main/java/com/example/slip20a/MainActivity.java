package com.example.slip20a;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    EditText num1, num2;
    Button btnDisplay;
    TextView result;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        num1 = findViewById(R.id.num1);
        num2 = findViewById(R.id.num2);
        btnDisplay = findViewById(R.id.btnDisplay);
        result = findViewById(R.id.result);

        btnDisplay.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String s1 = num1.getText().toString();
                String s2 = num2.getText().toString();

                if(s1.isEmpty() || s2.isEmpty()) {
                    Toast.makeText(MainActivity.this,
                            "Enter both numbers",
                            Toast.LENGTH_SHORT).show();
                    return;
                }

                int n1 = Integer.parseInt(s1);
                int n2 = Integer.parseInt(s2);

                // Reject if both numbers are greater than 20
                if(n1 > 20 && n2 > 20) {

                    Toast.makeText(MainActivity.this,
                            "Both numbers cannot be greater than 20",
                            Toast.LENGTH_LONG).show();

                    num1.setText("");
                    num2.setText("");
                    result.setText("");

                    num1.requestFocus();

                } else {

                    result.setText("First Number: " + n1 +
                            "\nSecond Number: " + n2);
                }
            }
        });
    }
}