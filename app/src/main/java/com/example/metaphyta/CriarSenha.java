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

public class CriarSenha extends AppCompatActivity {

    private EditText criarSenhaEditText;
    private EditText confirmarSenhaEditText;
    private Button avancarButton;
    private ImageButton backButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_criar_senha);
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
        criarSenhaEditText = findViewById(R.id.criarSenha);
        confirmarSenhaEditText = findViewById(R.id.ConfirmarSenha);
        avancarButton = findViewById(R.id.buttonAvancar);
        backButton = findViewById(R.id.voltar);
    }

    /**
     * Configura os listeners dos elementos clicáveis
     */
    private void setupClickListeners() {
        // Botão Avançar - valida senhas e navega para tela de nova análise
        avancarButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (validatePasswordFields()) {
                    // Se validação passou, navegar para tela de nova análise
                    Intent intent = new Intent(CriarSenha.this, NovaAnalise.class);
                    startActivity(intent);
                    // Finalizar todas as activities anteriores para evitar voltar ao cadastro
                    finishAffinity();
                } else {
                    // Se validação falhou, mostrar mensagem de erro específica
                    showValidationError();
                }
            }
        });

        // Botão de voltar - retorna para tela anterior
        backButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String caller = getIntent().getStringExtra("caller");
                if ("CadastroProdutor".equals(caller)) {
                    Intent intent = new Intent(CriarSenha.this, CadastroProdutor.class);
                    startActivity(intent);
                } else if ("CadastroAgronomo".equals(caller)) {
                    Intent intent = new Intent(CriarSenha.this, CadastroAgronomo.class);
                    startActivity(intent);
                }
                finish();
            }
        });
    }

    /**
     * Valida os campos de senha conforme critérios especificados
     * @return true se ambas as senhas são válidas e iguais, false caso contrário
     */
    private boolean validatePasswordFields() {
        String senha = criarSenhaEditText.getText().toString();
        String confirmarSenha = confirmarSenhaEditText.getText().toString();

        // Verificar se as senhas são iguais
        if (!senha.equals(confirmarSenha)) {
            return false;
        }

        // Validar se a senha atende aos critérios
        if (!isValidPassword(senha)) {
            return false;
        }

        return true;
    }

    /**
     * Valida se a senha atende aos critérios:
     * - 8 caracteres
     * - Pelo menos uma letra maiúscula
     * - Pelo menos uma letra minúscula
     * - Pelo menos um número
     * - Pelo menos um caracter especial
     * @param password String da senha a ser validada
     * @return true se válida, false caso contrário
     */
    private boolean isValidPassword(String password) {
        // Verifica se tem exatamente 8 caracteres
        if (password.length() != 8) {
            return false;
        }

        boolean hasUpperCase = false;
        boolean hasLowerCase = false;
        boolean hasDigit = false;
        boolean hasSpecialChar = false;

        // Verifica cada caracter da senha
        for (char c : password.toCharArray()) {
            if (Character.isUpperCase(c)) {
                hasUpperCase = true;
            } else if (Character.isLowerCase(c)) {
                hasLowerCase = true;
            } else if (Character.isDigit(c)) {
                hasDigit = true;
            } else if (!Character.isLetterOrDigit(c)) {
                hasSpecialChar = true;
            }
        }

        // Retorna true apenas se todos os critérios foram atendidos
        return hasUpperCase && hasLowerCase && hasDigit && hasSpecialChar;
    }

    /**
     * Mostra mensagem de erro específica baseada no tipo de validação que falhou
     */
    private void showValidationError() {
        String senha = criarSenhaEditText.getText().toString();
        String confirmarSenha = confirmarSenhaEditText.getText().toString();

        if (!senha.equals(confirmarSenha)) {
            Toast.makeText(this, "As senhas devem ser iguais para prosseguir!", Toast.LENGTH_LONG).show();
        } else if (!isValidPassword(senha)) {
            Toast.makeText(this, "A senha deve conter exatamente 8 caracteres com maiúscula, minúscula, número e caracter especial", Toast.LENGTH_LONG).show();
        }
    }
}
