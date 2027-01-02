package com.ujwalmantri.catchacat

import android.graphics.Bitmap
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.unit.dp

@Composable
fun CameraScreen(
    modifier: Modifier = Modifier,
) {
    var photo by remember { mutableStateOf<Bitmap?>(null) }

    val camera = rememberLauncherForActivityResult(
        ActivityResultContracts.TakePicturePreview()
    ) { result ->
        if (result != null) photo = result
    }

    Column(modifier = modifier.padding(16.dp)) {
        Text("Keep your distance. Don't chase, touch or feed cats.")
        Button(
            onClick = { camera.launch(null) },
            shape = RectangleShape
        ) {
            Text("Take photo")

        }
        photo?.let {
            Image(bitmap = it.asImageBitmap(), contentDescription = "Your cat photo.")
        }
    }
}