package com.ujwalmantri.catchacat

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ujwalmantri.catchacat.ui.theme.CatchACatTheme
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.RectangleShape

@Composable
fun CatCard(cat: Cat, modifier: Modifier = Modifier){

    var current by remember { mutableStateOf(cat) }

    Card(modifier = modifier.fillMaxWidth().padding(16.dp)){
        Column(modifier = Modifier.padding(16.dp)){
            Text(current.name, style = MaterialTheme.typography.titleLarge)
            Text("Locality: ${current.locality}")
            Text("Number of Sightings: ${current.numberOfSightings}")
            Button(onClick = {
                current = current.copy(numberOfSightings = current.numberOfSightings + 1)
            },
                shape = RectangleShape
            ){
                Text("I saw this Cat!")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun CatCardPreview(){
    CatchACatTheme {
        CatCard(
            cat = Cat(id = 1, name = "Mereoleona", locality = "Kothrud")
        )
    }
}