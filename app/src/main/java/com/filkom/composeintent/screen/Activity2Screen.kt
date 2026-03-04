package com.filkom.composeintent.screen

import android.app.Activity
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun activity2Screen()
{
    val context = LocalContext.current as Activity
    Column(modifier = Modifier.fillMaxSize(), verticalArrangement = Arrangement.Center, horizontalAlignment = Alignment.CenterHorizontally) {
        val intent=context.intent
        val bundle=intent.extras
        val data1=bundle?.getString("data1")
        Text(text = "Hello Activity2 $data1")
        Button(onClick = {}) {Text(text = "BACK") }
    }
}

@Composable
@Preview
fun activity2Preview()
{
    activity2Screen()
}