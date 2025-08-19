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

public class NovaAnalise extends AppCompatActivity {

    // Campos de entrada da análise
    private EditText dataAnaliseEditText;
    private EditText validadeAnaliseEditText;
    private EditText argilaEditText;
    private EditText smpEditText;
    private EditText acidezEditText;
    private EditText materiaOrganicaEditText;
    private EditText nitrogenioEditText;
    private EditText phEditText;
    private EditText fosforoEditText;
    private EditText potassioEditText;
    private EditText calcioEditText;
    private EditText magnesioEditText;
    private EditText enxofreEditText;
    private EditText ferroEditText;
    private EditText manganesEditText;
    private EditText cobreEditText;
    private EditText zincoEditText;
    private EditText boroEditText;
    private EditText ctcEditText;
    private EditText aluminioEditText;
    private EditText vanadioEditText;
    private EditText areiaEditText;
    private EditText silteEditText;

    private Button avancarButton;
    private ImageButton backButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_nova_analise);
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
        // Campos de data
        dataAnaliseEditText = findViewById(R.id.textDataAnalise);
        validadeAnaliseEditText = findViewById(R.id.textValidadeAnalise);

        // Campos de análise do solo
        argilaEditText = findViewById(R.id.argila);
        smpEditText = findViewById(R.id.SMP);
        acidezEditText = findViewById(R.id.acidez);
        materiaOrganicaEditText = findViewById(R.id.materiaOrganica);
        nitrogenioEditText = findViewById(R.id.nitrogenio);
        phEditText = findViewById(R.id.ph);
        fosforoEditText = findViewById(R.id.fosforo);
        potassioEditText = findViewById(R.id.potassio);
        calcioEditText = findViewById(R.id.calcio);
        magnesioEditText = findViewById(R.id.magnesio);
        enxofreEditText = findViewById(R.id.enxofre);
        ferroEditText = findViewById(R.id.ferro);
        manganesEditText = findViewById(R.id.manganes);
        cobreEditText = findViewById(R.id.cobre);
        zincoEditText = findViewById(R.id.zinco);
        boroEditText = findViewById(R.id.boro);
        ctcEditText = findViewById(R.id.ctc);
        aluminioEditText = findViewById(R.id.aluminio);
        vanadioEditText = findViewById(R.id.vanadio);
        areiaEditText = findViewById(R.id.areia);
        silteEditText = findViewById(R.id.silte);

        // Botões
        avancarButton = findViewById(R.id.buttonAvancar);
        backButton = findViewById(R.id.imageButton);
    }

    /**
     * Configura os listeners dos elementos clicáveis
     */
    private void setupClickListeners() {
        // Botão Avançar - valida campos e navega para tela de resultado da análise
        avancarButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (validateAnalysisFields()) {
                    // Se validação passou, navegar para tela de resultado da análise
                    Intent intent = new Intent(NovaAnalise.this, ResultadoAnalise.class);
                    startActivity(intent);
                } else {
                    // Se validação falhou, mostrar mensagem de erro
                    Toast.makeText(NovaAnalise.this, "Por favor, preencha todos os campos da análise", Toast.LENGTH_LONG).show();
                }
            }
        });

        // Botão de voltar - retorna para tela anterior
        backButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(NovaAnalise.this, CriarSenha.class);
                startActivity(intent);
            }
        });
    }

    /**
     * Valida se todos os campos obrigatórios da análise foram preenchidos
     * @return true se todos os campos estão preenchidos, false caso contrário
     */
    private boolean validateAnalysisFields() {
        // Lista de todos os campos EditText para validação
        EditText[] requiredFields = {
                dataAnaliseEditText, validadeAnaliseEditText, argilaEditText, smpEditText,
                acidezEditText, materiaOrganicaEditText, nitrogenioEditText, phEditText,
                fosforoEditText, potassioEditText, calcioEditText, magnesioEditText,
                enxofreEditText, ferroEditText, manganesEditText, cobreEditText,
                zincoEditText, boroEditText, ctcEditText, aluminioEditText,
                vanadioEditText, areiaEditText, silteEditText
        };

        // Verificar se todos os campos estão preenchidos
        for (EditText field : requiredFields) {
            String value = field.getText().toString().trim();
            // Verificar se o campo está vazio ou contém apenas o texto de hint
            if (value.isEmpty() || isHintText(value)) {
                return false;
            }
        }

        return true;
    }

    /**
     * Verifica se o texto é apenas um hint (placeholder) do campo
     * @param text Texto a ser verificado
     * @return true se for um hint, false caso contrário
     */
    private boolean isHintText(String text) {
        // Lista de textos que são considerados hints/placeholders
        String[] hintTexts = {
                "Data da análise", "Validade da análise", "Argila", "SMP", "Acidez",
                "Matéria orgânica", "Nitrôgenio", "pH", "Fósforo", "Potássio",
                "Cálcio", "Magnésio", "Enxofre", "Ferro", "Manganês", "Cobre",
                "Zinco", "Boro", "CTC", "Alumínio", "Vanádio", "Areia", "Silte"
        };

        for (String hint : hintTexts) {
            if (hint.equals(text)) {
                return true;
            }
        }
        return false;
    }
}
