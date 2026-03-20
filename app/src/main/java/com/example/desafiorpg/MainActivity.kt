package com.example.desafiorpg

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = Color(0xFF0F0F14)
                ) {
                    RpgApp()
                }
            }
        }
    }
}

@Composable
fun RpgApp() {
    var etapa by remember { mutableIntStateOf(0) }
    var confiouNaLuz by remember { mutableStateOf(false) }
    var aceitouPoderSombrio by remember { mutableStateOf(false) }

    val corTitulo = Color(0xFFFFC857)
    val corTexto = Color.White
    val corBotao = Color(0xFF2F6BFF)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        when (etapa) {

            0 -> {
                Text(
                    text = "O DESTINO DO ESCOLHIDO",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold,
                    color = corTitulo,
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(24.dp))

                Image(
                    painter = painterResource(id = R.drawable.scene_temple1),
                    contentDescription = "Templo e início da jornada",
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(220.dp)
                )

                Spacer(modifier = Modifier.height(24.dp))

                Text(
                    text = "Você é um guerreiro extremamente poderoso. Nos últimos dias, visões perturbadoras tomam sua mente. A mulher que você ama corre perigo, e o medo de perdê-la começa a consumir seu coração.",
                    color = corTexto,
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(24.dp))

                Button(
                    onClick = { etapa = 1 },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Começar história")
                }
            }

            1 -> {
                Text(
                    text = "VISÕES DO FUTURO",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = corTitulo,
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(24.dp))

                Image(
                    painter = painterResource(id = R.drawable.scene_dream2),
                    contentDescription = "Visão do futuro",
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(220.dp)
                )

                Spacer(modifier = Modifier.height(24.dp))

                Text(
                    text = "Você sonha repetidamente com a morte de sua esposa durante o nascimento dos filhos. O medo cresce, e duas vozes surgem dentro de você.",
                    color = corTexto,
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(24.dp))

                Button(
                    onClick = {
                        confiouNaLuz = true
                        etapa = 2
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Confiar nos mestres e manter a calma")
                }

                Spacer(modifier = Modifier.height(12.dp))

                Button(
                    onClick = {
                        confiouNaLuz = false
                        etapa = 2
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Buscar qualquer poder para impedir a tragédia")
                }
            }

            2 -> {
                Text(
                    text = "A OFERTA PROIBIDA",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = corTitulo,
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(24.dp))

                Image(
                    painter = painterResource(id = R.drawable.scene_chamber3),
                    contentDescription = "Tentação do poder sombrio",
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(220.dp)
                )

                Spacer(modifier = Modifier.height(24.dp))

                Text(
                    text = "Um líder sombrio percebe seu medo e promete revelar um poder proibido: a habilidade de salvar quem você ama da morte. Agora, sua decisão definirá todo o seu destino.",
                    color = corTexto,
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(24.dp))

                Button(
                    onClick = {
                        aceitouPoderSombrio = false
                        etapa = 3
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Recusar e permanecer fiel à luz")
                }

                Spacer(modifier = Modifier.height(12.dp))

                Button(
                    onClick = {
                        aceitouPoderSombrio = true
                        etapa = 3
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Aceitar o poder e seguir o lado sombrio")
                }
            }

            3 -> {
                if (confiouNaLuz && !aceitouPoderSombrio) {
                    Text(
                        text = "FINAL BOM",
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold,
                        color = corTitulo,
                        textAlign = TextAlign.Center
                    )

                    Spacer(modifier = Modifier.height(24.dp))

                    Image(
                        painter = painterResource(id = R.drawable.scene_light4),
                        contentDescription = "Final bom",
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(220.dp)
                    )

                    Spacer(modifier = Modifier.height(24.dp))

                    Text(
                        text = "Você domina o medo, rejeita o poder proibido e permanece no caminho da luz. Sua esposa sobrevive, seus filhos nascem em paz, e você se torna um respeitado mestre guardião.",
                        color = corTexto,
                        textAlign = TextAlign.Center
                    )
                } else {
                    Text(
                        text = "FINAL RUIM",
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold,
                        color = corTitulo,
                        textAlign = TextAlign.Center
                    )

                    Spacer(modifier = Modifier.height(24.dp))

                    Image(
                        painter = painterResource(id = R.drawable.scene_dark5),
                        contentDescription = "Final ruim",
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(220.dp)
                    )

                    Spacer(modifier = Modifier.height(24.dp))

                    Text(
                        text = "Consumido pelo medo de perder quem amava, você escolhe o poder sombrio. Aos poucos, perde sua paz, sua família e sua honra. O lado escuro vence, e seu destino se torna trágico.",
                        color = corTexto,
                        textAlign = TextAlign.Center
                    )
                }

                Spacer(modifier = Modifier.height(24.dp))

                Button(
                    onClick = {
                        etapa = 0
                        confiouNaLuz = false
                        aceitouPoderSombrio = false
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Jogar novamente")
                }
            }
        }
    }
}