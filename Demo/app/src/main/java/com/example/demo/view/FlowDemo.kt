package com.example.demo.view

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun FlowDemo() {

    val userList = listOf("User1", "User2", "User3", "User4", "User5"
    , "User6", "User7", "User8", "User9", "User10"
        , "User11", "User12", "User13", "User14", "User15"
        , "User16", "User17", "User18", "User19", "User20")
    Column(modifier = Modifier.fillMaxSize()
        .windowInsetsPadding(WindowInsets.safeDrawing),
        horizontalAlignment = Alignment.CenterHorizontally
    )
    {
        Text(modifier = Modifier.fillMaxWidth().background(Color.Red)
            , text = "Hello"
        
        )

        LazyColumn {
            itemsIndexed(
                items = userList
            ) { index, item ->
                Text(text = "Item at index $index is $item")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun FloDemoPreview() {
    FlowDemo()
}