package com.example.intentdemo;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    Button btnExplicit, btnImplicit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnExplicit =
                findViewById(R.id.btnExplicit);

        btnImplicit =
                findViewById(R.id.btnImplicit);

        // Explicit Intent
        btnExplicit.setOnClickListener(v -> {

            Intent explicitIntent =
                    new Intent(MainActivity.this,
                            SecondActivity.class);

            startActivity(explicitIntent);

        });

        // Implicit Intent
        btnImplicit.setOnClickListener(v -> {

            Intent implicitIntent =
                    new Intent(Intent.ACTION_VIEW);

            implicitIntent.setData(
                    Uri.parse("https://www.google.com"));

            startActivity(implicitIntent);

        });
    }
}