package com.example.metaphyta;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;

public class Splash extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        // Espera 3 segundos e abre a tela principal
        new Handler().postDelayed(() -> {
            startActivity(new Intent(Splash.this, Login.class));
            finish(); // Fecha a Splash
        }, 3000);
    }
}
