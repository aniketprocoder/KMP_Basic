
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.core.text.isDigitsOnly

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun First_Screen (){
    var name by remember { mutableStateOf("") }
    var greeting by remember { mutableStateOf("Welcome!") }
    MaterialTheme{
       Scaffold (
           topBar = {
               TopAppBar(
                   title = {
                       Box(
                           modifier = Modifier.fillMaxWidth().height(20.dp),
                           contentAlignment = Alignment.Center
                       ) {
                           Text("KMP UI Demo")
                       }
                   },
                   colors = TopAppBarDefaults.topAppBarColors(
                       containerColor = Color.Red,   // Background color
                       titleContentColor = Color.White,      // Title color
                       navigationIconContentColor = Color.White, // Nav icon color
                       actionIconContentColor = Color.White  // Action icons color
                   ),
                   navigationIcon = {
                       IconButton(onClick = {greeting = "Back Pressed!"}) {
                           Icon(Icons.Default.ArrowBack,
                               contentDescription = "Back"
                               )
                       }
                   },
                   actions = {
                       IconButton(onClick = { greeting = "Menu clicked!" }) {
                           Icon(Icons.Default.MoreVert, contentDescription = "Menu")
                       }
                   }
               )
           }
       ){innerPadding ->
           Column(
               modifier = Modifier
                   .padding(innerPadding)
                   .fillMaxSize()
                   .padding(16.dp),
               horizontalAlignment = Alignment.CenterHorizontally,
               verticalArrangement = Arrangement.Center
           ) {
               Text(greeting, style = MaterialTheme.typography.titleLarge)

               Spacer(modifier = Modifier.height(16.dp))

               OutlinedTextField(
                   value = name,
                   onValueChange = { name = it },
                   label = { Text("Enter your name") }
               )

               Spacer(modifier = Modifier.height(16.dp))

               Button(onClick = {
                   greeting = if (name.isDigitsOnly()) "Hello, $name 👋" else "Welcome!"
               }) {
                   Text("Greet Me")
               }
           }
       }
       }
    }
