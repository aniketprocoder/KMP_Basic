//
//
//import androidx.compose.foundation.background
//import androidx.compose.foundation.layout.*
//import androidx.compose.material3.*
//import androidx.compose.runtime.Composable
//import androidx.compose.ui.Alignment
//import androidx.compose.ui.Modifier
//import androidx.compose.ui.graphics.Brush
//import androidx.compose.ui.graphics.Color
//import androidx.compose.ui.unit.dp
//
//@Composable
//fun App() {
//    Scaffold(
//        topBar = { CustomAppBar() },
//        bottomBar = { CustomBottomBar() },
//        floatingActionButton = {
//            FloatingActionButton(onClick = { /* FAB click */ }) {
//                Text("+")
//            }
//        }
//    ) { innerPadding ->
//        // Main content area
//        Box(
//            modifier = Modifier
//                .fillMaxSize()
//                .padding(innerPadding),
//            contentAlignment = Alignment.Center
//        ) {
//            Text("Main Content Here")
//        }
//    }
//}
//
//@Composable
//fun CustomAppBar() {
//    // Custom AppBar with gradient background + custom height
//    Surface(
//        modifier = Modifier
//            .fillMaxWidth()
//            .height(80.dp), // 👈 control height
//        shadowElevation = 6.dp
//    ) {
//        Box(
//            modifier = Modifier
//                .fillMaxSize()
//                .background(
//                    brush = Brush.horizontalGradient(
//                        colors = listOf(Color.DarkGray)
//                    )
//                )
//                .padding(horizontal = 16.dp),
//            contentAlignment = Alignment.CenterStart
//        ) {
//            Text(
//                text = "Customized AppBar",
//                color = Color.White,
//                style = MaterialTheme.typography.titleLarge
//            )
//        }
//    }
//}
//
//
//@Composable
//fun CustomBottomBar() {
//    // Custom Bottom Bar with row of actions
//    Surface(
//        modifier = Modifier
//            .fillMaxWidth()
//            .height(65.dp), // 👈 control height
//        shadowElevation = 8.dp,
//        color = MaterialTheme.colorScheme.primary
//    ) {
//        Row(
//            modifier = Modifier
//                .fillMaxSize()
//                .padding(horizontal = 24.dp),
//            verticalAlignment = Alignment.CenterVertically,
//            horizontalArrangement = Arrangement.SpaceBetween
//        ) {
//            Text("Home", color = MaterialTheme.colorScheme.onPrimary)
//            Text("Search", color = MaterialTheme.colorScheme.onPrimary)
//            Text("Profile", color = MaterialTheme.colorScheme.onPrimary)
//        }
//    }
//}
