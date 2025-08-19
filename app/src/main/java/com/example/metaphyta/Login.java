package com.example.metaphyta;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Login extends AppCompatActivity {

    private EditText cpfEditText;
    private EditText passwordEditText;
    private Button loginButton;
    private Button cadastreSeButton;
    private TextView esqueceuSenhaTextView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_login);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Inicializar componentes da tela
        initializeComponents();
        
        // Configurar listeners dos botões
        setupButtonListeners();
        
        // Configurar máscara do CPF
        setupCpfMask();
    }

    /**
     * Inicializa os componentes da interface
     */
    private void initializeComponents() {
        cpfEditText = findViewById(R.id.cpf);
        passwordEditText = findViewById(R.id.password);
        loginButton = findViewById(R.id.buttonlogin);
        cadastreSeButton = findViewById(R.id.button2);
        esqueceuSenhaTextView = findViewById(R.id.textView3);
    }

    /**
     * Configura os listeners dos botões e elementos clicáveis
     */
    private void setupButtonListeners() {
        // Botão de Login - valida campos e navega se válido
        loginButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (validateLoginFields()) {
                    // Se validação passou, navegar para tela de nova análise
                    Intent intent = new Intent(Login.this, NovaAnalise.class);
                    startActivity(intent);
                } else {
                    // Se validação falhou, mostrar mensagem de erro
                    Toast.makeText(Login.this, "CPF deve ter 11 dígitos e senha deve ter 8 caracteres com maiúscula, minúscula, número e caracter especial", Toast.LENGTH_LONG).show();
                }
            }
        });

        // Botão de Cadastre-se - navega diretamente para escolha de conta
        cadastreSeButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Login.this, EscolhaConta.class);
                startActivity(intent);
            }
        });

        // Link "Redefinir Senha" - navega para tela de recuperação
        esqueceuSenhaTextView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Login.this, RecuperarSenha.class);
                startActivity(intent);
            }
        });
    }

    /**
     * Configura a máscara do CPF no formato 000.000.000-00
     */
    private void setupCpfMask() {
        cpfEditText.addTextChangedListener(new TextWatcher() {
            boolean isUpdating;
            String old = "";

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                String str = s.toString().replaceAll("[^0-9]", "");
                String mask = "###.###.###-##";
                String formatted = "";
                int i = 0;

                if (isUpdating) {
                    old = str;
                    isUpdating = false;
                    return;
                }

                for (char m : mask.toCharArray()) {
                    if (m != '#' && str.length() > old.length()) {
                        formatted += m;
                        continue;
                    }
                    try {
                        formatted += str.charAt(i);
                    } catch (Exception e) {
                        break;
                    }
                    i++;
                }

                isUpdating = true;
                cpfEditText.setText(formatted);
                cpfEditText.setSelection(formatted.length());
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        });
    }

    /**
     * Valida os campos de CPF e senha conforme critérios especificados
     * @return true se ambos os campos são válidos, false caso contrário
     */
    private boolean validateLoginFields() {
        String cpf = cpfEditText.getText().toString().trim();
        String password = passwordEditText.getText().toString();

        // Validar CPF - deve ter exatamente 11 dígitos
        if (!isValidCPF(cpf)) {
            return false;
        }

        // Validar senha - deve ter 8 caracteres com maiúscula, minúscula, número e caracter especial
        if (!isValidPassword(password)) {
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
}

