package gz.dam.simoncasidice

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val miViewModel = MyViewModel()

        setContent {
            Surface(
                modifier = Modifier.fillMaxSize(),
                color = Color.Gray
            ) {
                IU(miViewModel)
            }
        }
    }
}


@Preview(showBackground = true)
@Composable
fun FunPreview() {
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Color.Gray
        ){
        IU( MyViewModel())
    }
}
