package com.example.metaphyta;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class EscolhaConta extends AppCompatActivity {

    private CardView cardAgronomo;
    private CardView cardProdutor;
    private ImageButton backButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_escolha_conta);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Inicializar componentes da tela
        initializeComponents();
        
        // Configurar listeners dos elementos clicáveis
        setupClickListeners();
    }

    /**
     * Inicializa os componentes da interface
     */
    private void initializeComponents() {
        cardAgronomo = findViewById(R.id.cardAgronomo);
        cardProdutor = findViewById(R.id.cardProdutor);
        backButton = findViewById(R.id.voltar);
    }

    /**
     * Configura os listeners dos elementos clicáveis
     */
    private void setupClickListeners() {
        // Card Agrônomo - navega para tela de cadastro agrônomo
        cardAgronomo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(EscolhaConta.this, CadastroAgronomo.class);
                startActivity(intent);
            }
        });

        // Card Produtor - navega para tela de cadastro produtor
        cardProdutor.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(EscolhaConta.this, CadastroProdutor.class);
                startActivity(intent);
            }
        });

        // Botão de voltar - retorna para tela de login
        backButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish(); // Fecha a activity atual e retorna para a anterior (Login)
            }
        });
    }
}