package mx.edu.utez.regalo.ui.components

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun EtiquetaRegaloModal(
    de: String = "Ramón",
    para: String = "Luis",
    onAceptar: () -> Unit
) {
    AlertDialog(
        onDismissRequest = { /* Obligar a presionar el botón */ },
        containerColor = Color(0xFFFFF8E1), // Color crema tipo tarjeta
        shape = RoundedCornerShape(16.dp),
        title = {
            Text(
                text = "¡Luis, tienes un regalo!",
                fontWeight = FontWeight.Bold,
                color = Color(0xFF0D2A4F)
            )
        },
        text = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .border(2.dp, Color(0xFFB0BEC5), RoundedCornerShape(8.dp))
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = "De: $de",
                    fontSize = 18.sp,
                    fontFamily = FontFamily.Serif,
                    fontStyle = FontStyle.Italic,
                    color = Color.Black
                )
                HorizontalDivider(color = Color(0xFFB0BEC5))
                Text(
                    text = "Para: $para",
                    fontSize = 18.sp,
                    fontFamily = FontFamily.Serif,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Instrucciones: Agita tu teléfono sin detenerte durante 10 segundos para romper la envoltura. ¡Si te detienes, perderás progreso!",
                    fontSize = 13.sp,
                    color = Color.DarkGray
                )
            }
        },
        confirmButton = {
            Button(
                onClick = onAceptar,
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF0D2A4F))
            ) {
                Text("¡Intentar abrir!", color = Color.White)
            }
        }
    )
}
