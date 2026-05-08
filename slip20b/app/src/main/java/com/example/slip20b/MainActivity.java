package com.example.slip20b;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
public class MainActivity extends AppCompatActivity {
    EditText editTextTo, editTextSubject, editTextMessage; Button
            send;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        editTextTo = findViewById(R.id.editTextTo); editTextSubject =
                findViewById(R.id.editTextSubject); editTextMessage =
                findViewById(R.id.editTextMessage); send =
                findViewById(R.id.buttonSend);
        send.setOnClickListener(v -> {
            String to = editTextTo.getText().toString();
            String subject = editTextSubject.getText().toString(); String
                    message = editTextMessage.getText().toString();
            if (to.isEmpty()) { Toast.makeText(this,
                    "Enter Email",
                    Toast.LENGTH_SHORT).show();
                return;
            }
            Intent emailIntent = new Intent(Intent.ACTION_SEND);
            emailIntent.setType("message/rfc822");
            emailIntent.putExtra(Intent.EXTRA_EMAIL, new String[]{to});
            emailIntent.putExtra(Intent.EXTRA_SUBJECT, subject);
            emailIntent.putExtra(Intent.EXTRA_TEXT, message);
            Uri attachment = Uri.parse("android.resource://" + getPackageName() +
                    "/" + R.drawable.ic_launcher_foreground);
            emailIntent.putExtra(Intent.EXTRA_STREAM, attachment);
            try {
                startActivity(Intent.createChooser(emailIntent, "Choose Email App"));
            } catch (Exception e) {
                Toast.makeText(this, "No Email App Found",
                        Toast.LENGTH_SHORT).show();
            }
        });
    }
}