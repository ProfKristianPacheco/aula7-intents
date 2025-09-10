package com.example.aula7;

import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class TelaResultado extends AppCompatActivity {
    //DECLARAÇÃO DOS COMPONENTES DE TELA
    private TextView notaAluno;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_tela_resultado);

        //INICIALIZAÇÃO DO MEU ÚNICO COMPONENTE DE TELA (TEXTVIEW)
        notaAluno = findViewById(R.id.textViewNotaAlunoTelaResultado);

        //RECEBENDO A MÉDIA FINAL PASSADA PELA TELA ANTERIOR, A PARTIR DA SUA CHAVE
        float mediaFinal = getIntent().getFloatExtra("chaveMediaFinal", 0.0f);

        //EXIBINDO A MÉDIA FINAL RECEBIDA DA TELA ANTERIOR
        notaAluno.setText("A média do aluno é " + mediaFinal);
    }
}