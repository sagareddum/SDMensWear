package com.example.sdmenswear.views

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


@Preview(showBackground = true)
@Composable
fun PersonalDetailsScreen() {

    var editState by remember { mutableStateOf(false) }
    var name by remember { mutableStateOf(TextFieldValue("") ) }
    var storeName by remember { mutableStateOf(TextFieldValue("") ) }
    var email by remember { mutableStateOf(TextFieldValue("") ) }
    var phoneNumber by remember { mutableStateOf(TextFieldValue("")) }
    var address by remember { mutableStateOf(TextFieldValue("")) }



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
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                verticalAlignment = Alignment.Bottom,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column {
                    Text(
                        text = "My Personal",
                        style = MaterialTheme.typography.headlineLarge.copy(
                            fontWeight = FontWeight.Medium,
                            fontSize = 48.sp // Adjusted for better responsiveness
                        )
                    )
                    Text(
                        text = "Details",
                        style = MaterialTheme.typography.headlineLarge.copy(
                            fontWeight = FontWeight.Medium,
                            fontSize = 48.sp // Adjusted for better responsiveness
                        )
                    )
                }

                Button(
                    onClick = { editState = !editState },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.Black,
                        contentColor = Color.White
                    ),
                    shape = RoundedCornerShape(12.dp),
                    contentPadding = PaddingValues(horizontal = 20.dp, vertical = 8.dp),
                    modifier = Modifier.height(40.dp)
                ) {
                    Text(
                        text = if (editState) "Done" else "Edit"
                    )
                }
            }

            Column(
                modifier = Modifier
                    .padding(16.dp)
                    .shadow(elevation = 4.dp, shape = RoundedCornerShape(12.dp))
                    .clip(RoundedCornerShape(12.dp))
                    .background(Color.White),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Spacer(modifier = Modifier.height(16.dp))

                AppTextbox(
                    heading = "Name",
                    placeholder = "Enter Name",
                    enabled = editState,
                    value = name,
                    onValueChange = { name = it }
                )
                AppTextbox(
                    heading = "Store Name",
                    placeholder = "Enter Store Name",
                    enabled = editState,
                    value = storeName,
                    onValueChange = { storeName = it }
                )
                AppTextbox(
                    heading = "Email",
                    placeholder = "Enter Email",
                    enabled = editState,
                    value = email,
                    onValueChange = { email = it }
                )
                AppTextbox(
                    heading = "Phone",
                    placeholder = "Enter Phone",
                    enabled = editState,
                    value = phoneNumber,
                    onValueChange = { phoneNumber = it }
                )
                AppTextbox(
                    heading = "Address",
                    placeholder = "Enter Address",
                    enabled = editState,
                    value = address,
                    onValueChange = { address = it }
                )
                Spacer(modifier = Modifier.height(16.dp))

            }
        }
    }
}
