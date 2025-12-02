package com.example.viikkotehtava_4

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavController
import com.example.viikkotehtava_4.ui.screens.ScaffoldApp
import com.example.viikkotehtava_4.ui.theme.Viikkotehtava_4Theme

class MainActivity : ComponentActivity() {
    //@OptIn(ExperimentalMaterial3Api::class)
    /*   override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Viikkotehtava_4Theme {
 */
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Viikkotehtava_4Theme {
                ScaffoldApp()
            }
        }
    }
}



/*   Scaffold(
       modifier = Modifier.fillMaxSize(),
       topBar = {
           var expandedStatus by remember { mutableStateOf(false) }
           TopAppBar(
               colors = TopAppBarDefaults.topAppBarColors(
                   containerColor =
                       MaterialTheme.colorScheme.primaryContainer,
                   titleContentColor = MaterialTheme.colorScheme.primary,
               ),
               title = {
                   Text("My app")
               },
               navigationIcon = {
                   IconButton(onClick = { /* do something */ }) {
                       Icon(
                           imageVector = Icons.Filled.Menu,
                           contentDescription = "Menu icon"
                       )
                   }
               },
               actions = {
                   IconButton(onClick = { expandedStatus =!expandedStatus }) {
                       Icon(
                           imageVector = Icons.Filled.MoreVert,
                           contentDescription = "Open menu"
                       )
                   }
                   DropdownMenu(
                       expanded = expandedStatus,
                       onDismissRequest = { expandedStatus = false }
                   ) {
                       DropdownMenuItem(
                           text = { Text("Info") },
                           onClick = { /* Do something... */ }
                       )
                       DropdownMenuItem(
                           text = { Text("Settings") },
                           onClick = { /* Do something... */ }
                       )
                   }
                   }
           )
       }
   ) { innerPadding ->
       Greeting(
           name = "Android",
           modifier = Modifier.padding(innerPadding)
       )
   }
}
}
}
}



@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
Text(
text = "Hello $name!",
modifier = modifier
)
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
Viikkotehtava_4Theme {
Greeting("Android")
}
}
 */