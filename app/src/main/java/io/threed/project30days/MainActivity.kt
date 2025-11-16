package io.threed.project30days

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import io.threed.project30days.ui.DaysListScreen
import io.threed.project30days.ui.theme.Project30DaysTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Project30DaysTheme {
                DaysListScreen()
            }
        }
    }
}
