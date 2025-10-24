package gz.dam.simoncasidice

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview

class MainActivity : ComponentActivity() {

    private val model: MyViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Surface(
                modifier = Modifier.fillMaxSize(),
                color = Color.Gray
            ) {
                IU(model)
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
