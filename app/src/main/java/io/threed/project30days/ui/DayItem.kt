package io.threed.project30days.ui

import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.draw.clip
import io.threed.project30days.model.Day

@Composable
fun DayItem(day: Day) {
    var expanded by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
            .animateContentSize()  // ⭐ animasi expand
    ) {

        // Judul
        Text("Day ${day.id}", style = MaterialTheme.typography.labelMedium)
        Text(day.title, style = MaterialTheme.typography.titleMedium)

        Spacer(modifier = Modifier.height(8.dp))

        // ⭐ Gambar dengan ukuran rapi dan crop
        Image(
            painter = painterResource(id = day.imageRes),
            contentDescription = null,
            contentScale = ContentScale.Crop,     // ⭐️ BIAR GAMBAR RAPIIIII
            modifier = Modifier
                .fillMaxWidth()
                .height(180.dp)
                .clip(RoundedCornerShape(8.dp))  // Opsional, biar lebih bagus
        )

        // Tombol expand
        IconButton(onClick = { expanded = !expanded }) {
            Icon(
                imageVector = Icons.Default.ExpandMore,
                contentDescription = "Expand"
            )
        }

        // Deskripsi
        if (expanded) {
            Text(
                text = day.description,
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.padding(bottom = 12.dp)
            )
        }
    }
}
