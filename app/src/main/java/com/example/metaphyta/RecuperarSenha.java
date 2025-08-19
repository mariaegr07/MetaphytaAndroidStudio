package com.example.metaphyta;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class RecuperarSenha extends AppCompatActivity {

    private EditText emailEditText;
    private Button enviarButton;
    private ImageButton backButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_recuperar_senha);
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
        emailEditText = findViewById(R.id.email);
        enviarButton = findViewById(R.id.enviarEmail);
        
        // Encontrar o botão de voltar com o ID correto do layout
        backButton = findViewById(R.id.voltar);
    }

    /**
     * Configura os listeners dos elementos clicáveis
     */
    private void setupClickListeners() {
        // Botão Enviar - valida email e retorna para login
        enviarButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String email = emailEditText.getText().toString().trim();
                
                if (isValidEmail(email)) {
                    // Simular envio de email e mostrar mensagem de sucesso
                    Toast.makeText(RecuperarSenha.this, "Email de recuperação enviado para " + email, Toast.LENGTH_LONG).show();
                    
                    // Retornar para tela de login
                    navigateToLogin();
                } else {
                    // Mostrar mensagem de erro se email for inválido
                    Toast.makeText(RecuperarSenha.this, "Por favor, digite um email válido", Toast.LENGTH_SHORT).show();
                }
            }
        });

        // Botão de voltar (seta) - retorna para tela de login
        if (backButton != null) {
            backButton.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    navigateToLogin();
                }
            });
        }
    }

    /**
     * Valida se o email tem formato básico válido
     * @param email String do email a ser validado
     * @return true se válido, false caso contrário
     */
    private boolean isValidEmail(String email) {
        // Verificar se não está vazio
        if (email.isEmpty()) {
            return false;
        }
        
        // Verificar se contém @ e pelo menos um ponto após o @
        if (!email.contains("@")) {
            return false;
        }
        
        String[] parts = email.split("@");
        if (parts.length != 2) {
            return false;
        }
        
        // Verificar se há texto antes e depois do @
        if (parts[0].isEmpty() || parts[1].isEmpty()) {
            return false;
        }
        
        // Verificar se há pelo menos um ponto na parte do domínio
        if (!parts[1].contains(".")) {
            return false;
        }
        
        return true;
    }

    /**
     * Navega de volta para a tela de login
     */
    private void navigateToLogin() {
        // Criar intent para voltar para a tela de login
        Intent intent = new Intent(RecuperarSenha.this, Login.class);
        // Limpar o stack de activities para evitar voltar para recuperar senha
        intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
        startActivity(intent);
        finish(); // Fechar a activity atual
    }
}