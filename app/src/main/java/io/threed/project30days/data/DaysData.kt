package io.threed.project30days.data

import io.threed.project30days.R
import io.threed.project30days.model.Day

object DaysData {

    val days = listOf(

        Day(
            id = 1,
            title = "Take a Walk",
            description = "Spend 15 minutes outdoors",
            imageRes = R.drawable.day1
        ),

        Day(
            id = 2,
            title = "Drink Water",
            description = "Drink 8 glasses of water today",
            imageRes = R.drawable.day2
        ),

        Day(
            id = 3,
            title = "Read Something",
            description = "Read 10 pages of a book",
            imageRes = R.drawable.day3
        )
    )
}
