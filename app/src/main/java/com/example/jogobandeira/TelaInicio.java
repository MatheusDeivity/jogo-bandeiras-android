package com.example.jogobandeira;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import android.app.Activity;
import android.content.Intent;
import android.view.View;
import android.widget.Button;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;






        public class TelaInicio extends Activity {

            private Button botaoIniciar;

            @Override
            protected void onCreate(Bundle salvoEstadoInstancia) {
                super.onCreate(salvoEstadoInstancia);
                setContentView(R.layout.tela_inicio);

                botaoIniciar = findViewById(R.id.botaoIniciar);

                botaoIniciar.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        Intent irParaQuiz = new Intent(TelaInicio.this, TelaQuiz.class);
                        startActivity(irParaQuiz);
                        finish();
                    }
                });
            }
        }

