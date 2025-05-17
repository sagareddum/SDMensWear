package com.example.sdmenswear.views

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


@Composable
fun ProfileNav(
    name: String,
    canNav : Boolean,
    navigation: () -> Unit
){
    Column(
        modifier = Modifier
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .clickable(
                onClick = navigation
            )
    ) {
        Row(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = name,
                style = MaterialTheme.typography.bodyLarge.copy(
                    fontWeight = FontWeight.Normal,
                    fontSize = 20.sp
                )
            )
            if (canNav) {
                Spacer(modifier = Modifier.weight(1f))
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                    contentDescription = "Profile"
                )
            }
        }
        if (canNav) HorizontalDivider()
    }

}

@Composable
fun ProfileScreen(
    navigation: (String) -> Unit
) {
    Scaffold(
        containerColor = Color(0xFFF5F5F5), // Light grey background
        topBar = {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                contentDescription = "Profile",
                modifier = Modifier
                    .padding(WindowInsets.statusBars.asPaddingValues())
                    .padding(16.dp)
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier.padding(innerPadding)
        ) {
            Text(
                text = "Profile",
                style = MaterialTheme.typography.headlineLarge.copy(
                    fontWeight = FontWeight.Medium,
                    fontSize = 48.sp
                ),
                modifier = Modifier.padding(16.dp)
            )
            Column(
                modifier = Modifier
                    .padding(16.dp)
                    .shadow(elevation = 4.dp, shape = RoundedCornerShape(12.dp))
                    .clip(RoundedCornerShape(12.dp))
                    .background(Color.White)
            ) {
                ProfileNav(
                    name = "My personal Details",
                    canNav = true,
                    navigation = {
                        navigation("personalDetails")
                    }
                )
                ProfileNav(
                    name = "My Bank Details",
                    canNav = true,
                    navigation = {
                        navigation("bankDetails")
                    }
                )
                ProfileNav(
                    name = "My Empty Checks",
                    canNav = true,
                    navigation = {
                        navigation("checkDetails")
                    }
                )
                ProfileNav(
                    name = "Settings",
                    canNav = false,
                    navigation = {
                        navigation("settings")
                    }
                )
            }
        }
    }
}
