package com.candar.todoapp.utils

import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

fun Date.toReadableDateString(): String {
    val formatter = SimpleDateFormat("dd MMMM yyyy HH:mm")
    return formatter.format(this)
}