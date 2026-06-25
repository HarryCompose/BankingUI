package com.aristide.bankingui.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.aristide.bankingui.AppPreview
import com.aristide.bankingui.R

@Composable
fun  AuthScreen() {
    Column(
        modifier = Modifier.fillMaxSize()
    ) {
        Column(
            modifier = Modifier.fillMaxWidth()
        ) {
            Image(
                painter = painterResource(R.drawable.card),
                contentDescription = "Card-img",
                contentScale = ContentScale.Fit,
                modifier = Modifier.clip(RoundedCornerShape(bottomEnd = 20.dp))

            )
        }
        Column(
            modifier = Modifier.fillMaxWidth()
        ) {
                Text(
                    text = "Welcome to Smarter Banking",
                    fontSize = 52.sp,
                    fontWeight = FontWeight.ExtraBold
                )
        }
    }
}




@AppPreview
@Composable
fun  AuthPreview(modifier: Modifier = Modifier) {
    AuthScreen()
}