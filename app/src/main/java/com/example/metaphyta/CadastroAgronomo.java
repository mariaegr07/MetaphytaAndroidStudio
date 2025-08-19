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

public class CadastroAgronomo extends AppCompatActivity {

    private EditText nomeEditText;
    private EditText sobrenomeEditText;
    private EditText dataNascimentoEditText;
    private EditText cpfEditText;
    private EditText telefoneEditText;
    private EditText emailEditText;
    private EditText creaEditText;
    private Button avancarButton;
    private ImageButton backButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_cadastro_agronomo);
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
        nomeEditText = findViewById(R.id.nomeAgronomo);
        sobrenomeEditText = findViewById(R.id.sobrenomeAgronomo);
        dataNascimentoEditText = findViewById(R.id.dataNascimento);
        cpfEditText = findViewById(R.id.Cpf);
        telefoneEditText = findViewById(R.id.telefone);
        emailEditText = findViewById(R.id.enderecoEmail);
        creaEditText = findViewById(R.id.numeroCrea);
        avancarButton = findViewById(R.id.buttonAvancar);
        backButton = findViewById(R.id.voltar);
    }

    /**
     * Configura os listeners dos elementos clicáveis
     */
    private void setupClickListeners() {
        // Botão Avançar - valida campos e navega para tela de criar senha
        avancarButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (validateCadastroFields()) {
                    // Se validação passou, navegar para tela de criar senha
                    Intent intent = new Intent(CadastroAgronomo.this, CriarSenha.class);
                    intent.putExtra("caller", "CadastroAgronomo");
                    startActivity(intent);
                } else {
                    // Se validação falhou, mostrar mensagem de erro
                    Toast.makeText(CadastroAgronomo.this, "Por favor, preencha todos os campos corretamente", Toast.LENGTH_LONG).show();
                }
            }
        });

        // Botão de voltar - retorna para tela de escolha de conta
        backButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish(); // Fecha a activity atual e retorna para a anterior
            }
        });
    }

    /**
     * Valida os campos do formulário de cadastro
     * @return true se todos os campos são válidos, false caso contrário
     */
    private boolean validateCadastroFields() {
        String nome = nomeEditText.getText().toString().trim();
        String sobrenome = sobrenomeEditText.getText().toString().trim();
        String dataNascimento = dataNascimentoEditText.getText().toString().trim();
        String cpf = cpfEditText.getText().toString().trim();
        String telefone = telefoneEditText.getText().toString().trim();
        String email = emailEditText.getText().toString().trim();
        String crea = creaEditText.getText().toString().trim();

        // Verificar se todos os campos estão preenchidos
        if (nome.isEmpty() || sobrenome.isEmpty() || dataNascimento.isEmpty() ||
                cpf.isEmpty() || telefone.isEmpty() || email.isEmpty() || crea.isEmpty()) {
            return false;
        }

        // Validar CPF (11 dígitos)
        if (!isValidCPF(cpf)) {
            return false;
        }

        // Validar email básico
        if (!isValidEmail(email)) {
            return false;
        }

        return true;
    }

    /**
     * Valida se o CPF tem exatamente 11 dígitos numéricos
     * @param cpf String do CPF a ser validado
     * @return true se válido, false caso contrário
     */
    private boolean isValidCPF(String cpf) {
        // Remove caracteres não numéricos
        cpf = cpf.replaceAll("[^0-9]", "");

        // Verifica se tem exatamente 11 dígitos
        return cpf.length() == 11;
    }

    /**
     * Valida se o email tem formato básico válido
     * @param email String do email a ser validado
     * @return true se válido, false caso contrário
     */
    private boolean isValidEmail(String email) {
        return email.contains("@") && email.contains(".");
    }
}
