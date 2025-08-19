package com.example.metaphyta;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main); // Layout da MainActivity


        Intent intent = new Intent(MainActivity.this, Splash.class);
        startActivity(intent);


        finish();
    }
}
