package ntnu.no.assignmentgui2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ntnu.no.assignmentgui2.ui.theme.GeologyAppTheme

data class Mineral(val name: String, val color: String, val hardness: Double)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { //Drawing space
            GeologyAppTheme { //Function in Theme.kt
                Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
                    MineralScreen()
                }
            }
        }
    }
}

@Composable
fun MineralScreen() {
    var minerals by remember { mutableStateOf(listOf<Mineral>()) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Snus Brothers", style = MaterialTheme.typography.headlineMedium, fontSize = 24.sp)
        //Using Theme function in theme.kt

        Spacer(modifier = Modifier.height(16.dp)) //Space padding

        Button(onClick = {
            minerals = listOf(
                Mineral("Quartz", "Colorless", 7.0),
                Mineral("Garnet", "Red", 6.5),
                Mineral("Mica", "Black", 2.5),
                Mineral("Stone", "Blue", 3.0),
                Mineral("Another stone", "purple", 4.0),
                Mineral("Stone1", "White", 10.0),
                Mineral("Stone2", "Green", 5.0),
                Mineral("Quartz", "Colorless", 7.0),
                Mineral("Garnet", "Red", 6.5)
            )
        }) {
            Text("Print Minerals")
        }

        Spacer(modifier = Modifier.height(16.dp))  //Space padding

        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
        ) {
            LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) { // Scrollable
                items(minerals) { mineral ->
                    Card(modifier = Modifier.fillMaxWidth()) { //Each mineral is a card
                        Column(modifier = Modifier.padding(12.dp)) {
                            Text("Name: ${mineral.name}")
                            Text("Color: ${mineral.color}")
                            Text("Hardness: ${mineral.hardness}")
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp)) //Space between minerals and buttons

        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            Button(onClick = { }) { Text("Add") } //TODO
            Button(onClick = { }) { Text("Update") } //TODO
            Button(onClick = { }) { Text("Delete") } //TODO
        }
    }
}
