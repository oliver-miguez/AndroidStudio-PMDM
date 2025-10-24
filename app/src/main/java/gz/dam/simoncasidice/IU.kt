package gz.dam.simoncasidice


import android.util.Log
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun IU(miViewModel: MyViewModel) {

    val puntuacionActual by miViewModel.puntuacion.observeAsState(0)

    Column(
        modifier = Modifier.fillMaxSize(), // Ocupa toda la pantalla
        horizontalAlignment = Alignment.CenterHorizontally, // Centra horizontalmente
        verticalArrangement = Arrangement.Center // Centra verticalmente
    ) {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp), // Ocupa el ancho y añade padding
            horizontalArrangement = Arrangement.SpaceEvenly, // Distribuye los botones
            verticalAlignment = Alignment.CenterVertically
        ) {
            Boton(miViewModel, Colores.CLASE_ROJO)
            Boton(miViewModel, Colores.CLASE_VERDE)
            Boton(miViewModel, Colores.CLASE_AZUL)
            Boton(miViewModel, Colores.CLASE_AMARILLO)
        }

        // Spacer para separar los botones del resto de la UI
        Spacer(modifier = Modifier.size(32.dp))

        // Spacer
        Spacer(modifier = Modifier.size(16.dp))

        // Botón de Start
        Boton_Start(miViewModel, Colores.CLASE_START)

        puntuacion(puntuacionActual)

    }

}

@Composable
fun Boton(miViewModel: MyViewModel, enumColor: Colores) {

    val tagLog = "miDebug"

    Spacer(modifier = Modifier.size(10.dp))

    Button(
        colors =  ButtonDefaults.buttonColors(enumColor.color),
        onClick = {
            Log.d(tagLog, "Dentro del boton: ${enumColor.ordinal}")
            miViewModel.comprobar(enumColor.ordinal)
        },
        modifier = Modifier
            .size((80).dp, (500).dp)
    ) {
        Text(
            text = enumColor.txt,
            fontSize = 25.sp,
            // 'style' nos permite añadir efectos como la sombra
            style = androidx.compose.ui.text.TextStyle(
                shadow = Shadow(
                    color = Color.Black,     // El color de la sombra/borde
                    offset = Offset(4f, 4f), // Desplazamiento de la sombra (X, Y)
                    blurRadius = 8f          // El desenfoque o "difuminado" de la sombra
                )
            )
        )
    }
}

@Composable
fun Boton_Start(miViewModel: MyViewModel, enumColor: Colores) {

    val tagLog = "miDebug"

    Spacer(modifier = Modifier.size(40.dp))
    Button(
        colors =  ButtonDefaults.buttonColors(enumColor.color),
        onClick = {
            Log.d(tagLog, "Dentro del Start")
            miViewModel.crearRandom()
        },
        modifier = Modifier
            .size((300).dp, (100).dp)
    ) {
        Text(
            text = enumColor.txt,
            fontSize = 25.sp,
            // 'style' nos permite añadir efectos como la sombra
            style = androidx.compose.ui.text.TextStyle(
                shadow = Shadow(
                    color = Color.Black,     // El color de la sombra/borde
                    offset = Offset(4f, 4f), // Desplazamiento de la sombra (X, Y)
                    blurRadius = 8f          // El desenfoque o "difuminado" de la sombra
                )
            )
        )
    }
}

@Composable
fun puntuacion(puntuacionActual: Int){
    Text(
        text = "Puntos: $puntuacionActual",
        fontSize = 25.sp,
    )

}


/**
 * Preview de la interfaz de usuario
 */

@Preview(showBackground = true)
@Composable
fun IUPreview() {
    IU(MyViewModel())
}