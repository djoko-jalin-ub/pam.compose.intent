package com.filkom.composeintent.screen

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.compose.LocalActivity
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat.startActivity
import com.filkom.composeintent.Activity2


@Composable
fun mainScreen() {
    val context = LocalContext.current
    Column(
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .padding(all = 50.dp)
            .fillMaxHeight()
            .fillMaxWidth()
    ) {
        Text(text = "Hello World")
        Button(onClick = {
            val intent = Intent(context, Activity2::class.java)
            val bundle = Bundle()
            bundle.putString("data1", "value1")
            intent.putExtras(bundle)
            context.startActivity(intent)
        }) { Text(text = "OK") }
        Button(onClick = {
            val uri = Uri.parse("https://filkom.ub.ac.id/")
            val intent = Intent(Intent.ACTION_VIEW, uri)
            context.startActivity(intent)
        }) { Text(text = "VIEW") }
    }
}

@Composable
@Preview
fun mainPreview() {
    mainScreen()
}