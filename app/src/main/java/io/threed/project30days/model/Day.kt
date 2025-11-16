package io.threed.project30days.model

import androidx.annotation.DrawableRes

data class Day(
    val id: Int,
    val title: String,
    val description: String,
    @DrawableRes val imageRes: Int
)
