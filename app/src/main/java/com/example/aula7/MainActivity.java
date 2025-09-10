package com.example.aula7;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    //DECLARAÇÃO DOS COMPONENTES DE TELA
     private EditText nota1;
     private EditText nota2;
     private Button calcular;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        //INICIALIZAÇÃO DOS COMPONENTES DE TELA
        nota1 = findViewById(R.id.editTextNota1);
        nota2 = findViewById(R.id.editTextNota2);
        calcular = findViewById(R.id.buttonCalcularNota);

        calcular.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                //CAPTUREI O VALOR QUE O USUÁRIO DIGITOU EM NOTA 1 E NOTA 2
                String nota1Str = nota1.getText().toString();
                String nota2Str = nota2.getText().toString();

                //TRANSFORMEI NOTA 1 E NOTA 2 EM FLOAT PRA FAZER O CÁLCULO DA MÉDIA
                float nota1Float = Float.parseFloat(nota1Str);
                float nota2Float = Float.parseFloat(nota2Str);

                //CÁLCULO DA MÉDIA COM PESOS
                float mediaFinal = (((nota1Float * 4) + (nota2Float * 6))/ 10);

                //CRIAÇÃO DO INTENT PRA TROCA DE TELAS. INFORMEI NO CONSTRUTOR A TELA DE ORIGEM "MainActivity.this" E A TELA DE DESTINO "TelaResultado.class"
                Intent chamaProximaTela = new Intent(MainActivity.this, TelaResultado.class);

                //USEI O INTENT PRA PASSAR A MÉDIA FINAL PRA PRÓXIMA TELA ANTES DE CHAMÁ-LA
                chamaProximaTela.putExtra("chaveMediaFinal",mediaFinal);

                //CHAMANDO A PRÓXIMA TELA
                startActivity(chamaProximaTela);

            }
        });
    }

}