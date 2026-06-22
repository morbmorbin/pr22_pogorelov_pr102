package com.example.pr22

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.itemsIndexed
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MemoryGameScreen()
        }
    }
    @Composable
    fun MemoryGameScreen() {

        val images = listOf(
            R.drawable.album1,
            R.drawable.album2,
            R.drawable.album3,
            R.drawable.album4,
            R.drawable.album5,
            R.drawable.album6,
            R.drawable.album7,
            R.drawable.album8,
            R.drawable.album9,
            R.drawable.album10,
            R.drawable.album11,
            R.drawable.album12,
            R.drawable.album13,
            R.drawable.album14,
            R.drawable.album15,
            R.drawable.album16,
            R.drawable.album17,
            R.drawable.album18
        )

        var restartKey by remember {
            mutableStateOf(0)
        }

        val cards = remember(restartKey) {

            val list = mutableListOf<CardItem>()

            images.forEach {
                list.add(CardItem(it))
                list.add(CardItem(it))
            }

            list.shuffled().toMutableStateList()
        }

        var moves by remember {
            mutableStateOf(0)
        }

        var gameOver by remember {
            mutableStateOf(false)
        }

        var firstCardIndex by remember {
            mutableStateOf<Int?>(null)
        }

        var secondCardIndex by remember {
            mutableStateOf<Int?>(null)
        }

        val scope = rememberCoroutineScope()

        Column(
            modifier = Modifier.fillMaxSize()
        ) {

            Text(
                text = "Ходы: $moves",
                modifier = Modifier.padding(16.dp)
            )

            LazyVerticalGrid(
                columns = GridCells.Fixed(6),
                modifier = Modifier.fillMaxSize()
            ) {

                itemsIndexed(cards) { index, card ->

                    Box(
                        modifier = Modifier
                            .padding(2.dp)
                            .size(60.dp)
                            .clickable {

                                if (card.isMatched || card.isOpen)
                                    return@clickable

                                if (secondCardIndex != null)
                                    return@clickable

                                card.isOpen = true

                                if (firstCardIndex == null) {

                                    firstCardIndex = index

                                } else {

                                    secondCardIndex = index
                                    moves++

                                    scope.launch {

                                        delay(1000)

                                        val first = cards[firstCardIndex!!]
                                        val second = cards[secondCardIndex!!]

                                        if (first.imageRes == second.imageRes) {

                                            first.isMatched = true
                                            second.isMatched = true
                                            if (cards.all { it.isMatched }) {
                                                gameOver = true
                                            }

                                        } else {

                                            first.isOpen = false
                                            second.isOpen = false
                                        }

                                        firstCardIndex = null
                                        secondCardIndex = null
                                    }
                                }
                            },
                        contentAlignment = Alignment.Center
                    ) {

                        when {

                            card.isMatched -> {
                                Spacer(
                                    modifier = Modifier.size(60.dp)
                                )
                            }

                            card.isOpen -> {
                                Image(
                                    painter = painterResource(card.imageRes),
                                    contentDescription = null,
                                    modifier = Modifier.fillMaxSize()
                                )
                            }

                            else -> {
                                Box(
                                    modifier = Modifier
                                        .fillMaxSize()
                                        .background(MaterialTheme.colorScheme.primary)
                                )
                            }
                        }
                    }
                }
            }
        }
        if (gameOver) {

            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Text(
                    text = "Игра окончена"
                )

                Text(
                    text = "Ходов: $moves"
                )

                androidx.compose.material3.Button(
                    onClick = {

                        moves = 0
                        gameOver = false

                        firstCardIndex = null
                        secondCardIndex = null

                        restartKey++
                    }
                ) {
                    Text("Новая игра")
                }
            }
        }
    }


}