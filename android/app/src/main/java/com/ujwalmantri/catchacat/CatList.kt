package com.ujwalmantri.catchacat

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.ujwalmantri.catchacat.ui.theme.CatchACatTheme

val sampleCats = listOf(
    Cat(id = 1, name = "Oreo", locality = "Vanaz"),
    Cat(id = 2, name = "Milo", locality = "Kothrud"),
    Cat(id = 3, name = "Luna", locality = "FC Road"),
    Cat(id = 4, name = "Chloe", locality = "Yerwada"),
    Cat(id = 5, name = "Leo", locality = "Kothrud"),
    Cat(id = 6, name = "Daisy", locality = "Viman Nagar"),
    Cat(id = 7, name = "Mochi", locality = "FC Road"),
    Cat(id = 8, name = "Ruby", locality = "Kothrud"),
    Cat(id = 9, name = "Finn", locality = "Yerwada"),
    Cat(id = 10, name = "Nero", locality = "Deccan Gymkhana"),
    Cat(id = 11, name = "Erza", locality = "Kothrud"),
    Cat(id = 12, name = "Maki", locality = "Camp"),
    Cat(id = 13, name = "Violet", locality = "Swargate"),
    Cat(id = 14, name = "Vanessa", locality = "Kothrud"),
    Cat(id = 15, name = "Mereoleona", locality = "Kothrud"),
    )


@Composable
fun CatList(
    initial: List<Cat>,
    modifier: Modifier = Modifier
){
    var cats by remember { mutableStateOf(initial) }

    LazyColumn(modifier = modifier) {
        items(items = cats, key = {it.id}) { cat ->
            CatCard(
                cat = cat,
                onSighting = {
                    cats = cats.map {
                        if (it.id == cat.id) it.copy(numberOfSightings = it.numberOfSightings + 1) else it
                    }
                }
            )
        }
    }
}



@Preview(showBackground = true)
@Composable
fun CatListPreview(){
    CatchACatTheme {
        CatList(
            initial = sampleCats
        )
    }
}