import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.material.icons.*
import androidx.compose.material.icons.filled.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.*
import androidx.compose.ui.graphics.Color.Companion.Green
import androidx.compose.ui.layout.VerticalAlignmentLine
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.*
import org.example.project106.R


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FirstScreen () {
    MaterialTheme{
        Scaffold(
            topBar = {
                TopAppBar(
                    title = {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(20.dp),
                            contentAlignment = Alignment.Center
                        ){
                            Text("Ganesh")
                        }
                    },
                   colors = TopAppBarDefaults.topAppBarColors(
                       containerColor = Color.Red,
                       titleContentColor = Color.Green
                ),)
            }
                ){
            innerPadding ->
            Column(
                modifier = Modifier
                    .padding(innerPadding)
                    .padding(20.dp)
            ){
                Row(
                    modifier = Modifier.fillMaxSize()
                ){
                    Image(painter = painterResource(id = R.drawable.image),
                        contentDescription =null,
                        modifier = Modifier
                            .size(40.dp)
                            .clip(CircleShape)

                        )
                }
            }
        }
    }
}

