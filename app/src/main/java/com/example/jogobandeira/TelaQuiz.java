package com.example.jogobandeira;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import android.app.Activity;
import android.graphics.Color;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;






        public class TelaQuiz extends Activity {

            private ImageView imagemDaBandeira;
            private Button botaoOpcaoUm;
            private Button botaoOpcaoDois;
            private Button botaoOpcaoTres;
            private Button botaoOpcaoQuatro;
            private TextView textoPlacar;
            private TextView textoResultado;

            private List<Pergunta> listaDePerguntas;
            private int indiceAtual;
            private int pontos;

            @Override
            protected void onCreate(Bundle salvoEstadoInstancia) {
                super.onCreate(salvoEstadoInstancia);
                setContentView(R.layout.tela_quiz);

                imagemDaBandeira = findViewById(R.id.imagemBandeira);
                botaoOpcaoUm = findViewById(R.id.botaoUm);
                botaoOpcaoDois = findViewById(R.id.botaoDois);
                botaoOpcaoTres = findViewById(R.id.botaoTres);
                botaoOpcaoQuatro = findViewById(R.id.botaoQuatro);
                textoPlacar = findViewById(R.id.textoPlacar);
                textoResultado = findViewById(R.id.textoResultado);

                listaDePerguntas = criarPerguntas();
                Collections.shuffle(listaDePerguntas);

                mostrarProximaPergunta();

                View.OnClickListener ouvinteDeClique = new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        verificarResposta((Button) view);
                    }
                };

                botaoOpcaoUm.setOnClickListener(ouvinteDeClique);
                botaoOpcaoDois.setOnClickListener(ouvinteDeClique);
                botaoOpcaoTres.setOnClickListener(ouvinteDeClique);
                botaoOpcaoQuatro.setOnClickListener(ouvinteDeClique);
            }

            private List<Pergunta> criarPerguntas() {
                List<Pergunta> perguntas = new ArrayList<>();
                perguntas.add(new Pergunta(R.drawable.brasil, "Brasil", "Argentina", "Portugal", "México", "Brasil"));
                perguntas.add(new Pergunta(R.drawable.franca, "Alemanha", "França", "Espanha", "Itália", "França"));
                perguntas.add(new Pergunta(R.drawable.japao, "Coreia", "China", "Japão", "Tailândia", "Japão"));
                perguntas.add(new Pergunta(R.drawable.estados_unidos, "Canadá", "Estados Unidos", "Inglaterra", "Austrália", "Estados Unidos"));
                perguntas.add(new Pergunta(R.drawable.alemanha, "Suíça", "Bélgica", "Alemanha", "Dinamarca", "Alemanha"));
                perguntas.add(new Pergunta(R.drawable.italia, "França", "Itália", "Espanha", "Grécia", "Itália"));
                perguntas.add(new Pergunta(R.drawable.canada, "Canadá", "Estados Unidos", "Rússia", "Noruega", "Canadá"));
                perguntas.add(new Pergunta(R.drawable.portugal, "Espanha", "Portugal", "Brasil", "França", "Portugal"));
                perguntas.add(new Pergunta(R.drawable.mexico, "México", "Argentina", "Chile", "Peru", "México"));
                perguntas.add(new Pergunta(R.drawable.inglaterra, "Austrália", "Escócia", "Inglaterra", "Irlanda", "Inglaterra"));
                return perguntas;
            }

            private void mostrarProximaPergunta() {
                if (indiceAtual < listaDePerguntas.size()) {
                    Pergunta pergunta = listaDePerguntas.get(indiceAtual);
                    imagemDaBandeira.setImageResource(pergunta.imagem);
                    botaoOpcaoUm.setText(pergunta.opcaoUm);
                    botaoOpcaoDois.setText(pergunta.opcaoDois);
                    botaoOpcaoTres.setText(pergunta.opcaoTres);
                    botaoOpcaoQuatro.setText(pergunta.opcaoQuatro);
                    textoResultado.setText("");
                    restaurarCorDosBotoes();
                } else {
                    textoResultado.setText("Fim do Quiz! Pontuação final: " + pontos + "/10");
                    imagemDaBandeira.setVisibility(View.INVISIBLE);
                    botaoOpcaoUm.setVisibility(View.INVISIBLE);
                    botaoOpcaoDois.setVisibility(View.INVISIBLE);
                    botaoOpcaoTres.setVisibility(View.INVISIBLE);
                    botaoOpcaoQuatro.setVisibility(View.INVISIBLE);
                }
            }

            private void verificarResposta(Button botaoClicado) {
                Pergunta pergunta = listaDePerguntas.get(indiceAtual);
                String respostaEscolhida = botaoClicado.getText().toString();

                if (respostaEscolhida.equals(pergunta.respostaCorreta)) {
                    pontos = pontos + 1;
                    textoResultado.setText("Correto! :)");
                    botaoClicado.setBackgroundColor(Color.GREEN);
                } else {
                    textoResultado.setText("Errado! Resposta correta: " + pergunta.respostaCorreta);
                    botaoClicado.setBackgroundColor(Color.RED);
                }

                textoPlacar.setText("Pontuação: " + pontos);

                indiceAtual = indiceAtual + 1;

                botaoOpcaoUm.postDelayed(new Runnable() {
                    @Override
                    public void run() {
                        mostrarProximaPergunta();
                    }
                }, 2000);
            }

            private void restaurarCorDosBotoes() {
                botaoOpcaoUm.setBackgroundColor(Color.LTGRAY);
                botaoOpcaoDois.setBackgroundColor(Color.LTGRAY);
                botaoOpcaoTres.setBackgroundColor(Color.LTGRAY);
                botaoOpcaoQuatro.setBackgroundColor(Color.LTGRAY);
            }

            private class Pergunta {
                int imagem;
                String opcaoUm;
                String opcaoDois;
                String opcaoTres;
                String opcaoQuatro;
                String respostaCorreta;

                Pergunta(int imagem, String opcaoUm, String opcaoDois, String opcaoTres, String opcaoQuatro, String respostaCorreta) {
                    this.imagem = imagem;
                    this.opcaoUm = opcaoUm;
                    this.opcaoDois = opcaoDois;
                    this.opcaoTres = opcaoTres;
                    this.opcaoQuatro = opcaoQuatro;
                    this.respostaCorreta = respostaCorreta;
                }
            }
        }

