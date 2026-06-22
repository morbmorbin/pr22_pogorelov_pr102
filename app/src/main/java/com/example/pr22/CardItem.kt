package com.example.pr22

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

class CardItem(
    val imageRes: Int
) {
    var isOpen by mutableStateOf(false)
    var isMatched by mutableStateOf(false)
}