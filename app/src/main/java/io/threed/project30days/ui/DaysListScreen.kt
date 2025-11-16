package io.threed.project30days.ui

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import io.threed.project30days.data.DaysData

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DaysListScreen() {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(text = "30 Days Challenge") }
            )
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier.padding(paddingValues)
        ) {
            items(DaysData.days) { day ->
                DayItem(day) // memanggil item harian
            }
        }
    }
}
