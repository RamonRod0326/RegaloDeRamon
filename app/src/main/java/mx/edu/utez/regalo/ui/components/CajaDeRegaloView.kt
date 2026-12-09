package mx.edu.utez.regalo.ui.components

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun CajaDeRegaloView(
    progreso: Float,
    estaAgitando: Boolean,
    estaDecayendo: Boolean
) {
    // Pequeña vibración visual en la rotación cuando se agita
    val rotacionAnimada by animateFloatAsState(
        targetValue = if (estaAgitando) 4f else 0f,
        label = "vibracion"
    )

    // Envoltorio azul marino con listón plateado (tipo uniforme de piloto)
    val azulPapel = Color(0xFF0D2A4F)
    val plataListon = Color(0xFFCFD8DC)
    val plataBorde = Color(0xFF90A4AE)
    val colorIndicador = if (estaDecayendo) Color(0xFFE65100) else azulPapel

    val textoEstado = when {
        estaAgitando -> "¡Sigue así!"
        estaDecayendo -> "¡Se enfría!"
        else -> "¡Agítame!"
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(azulPapel),
        contentAlignment = Alignment.Center
    ) {
        // Listón Vertical
        Box(
            modifier = Modifier
                .fillMaxHeight()
                .width(70.dp)
                .background(plataListon)
                .border(2.dp, plataBorde)
        )

        // Listón Horizontal
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(70.dp)
                .background(plataListon)
                .border(2.dp, plataBorde)
        )

        // Moño Central e Indicador de Progreso
        Box(
            modifier = Modifier
                .size(160.dp)
                .rotate(rotacionAnimada)
                .shadow(12.dp, CircleShape)
                .clip(CircleShape)
                .background(Color.White),
            contentAlignment = Alignment.Center
        ) {
            CircularProgressIndicator(
                progress = { progreso },
                modifier = Modifier
                    .fillMaxSize()
                    .padding(8.dp),
                color = colorIndicador,
                strokeWidth = 10.dp,
                trackColor = Color.LightGray.copy(alpha = 0.4f)
            )
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = "${(progreso * 100).toInt()}%",
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold,
                    color = colorIndicador
                )
                Text(
                    text = textoEstado,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium,
                    color = if (estaDecayendo) Color(0xFFE65100) else Color.DarkGray
                )
            }
        }
    }
}
