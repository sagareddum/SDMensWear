package com.example.sdmenswear.views

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog



@Composable
fun AddEditReturnDialog(
    onDismiss: () -> Unit,
    onDone: (String, String, String, String, String, String) -> Unit
) {
    var ReturnNumber by remember { mutableStateOf(TextFieldValue("")) }
    var Amount by remember { mutableStateOf(TextFieldValue("")) }
    var DebitNoteDate by remember { mutableStateOf("") }
    var TransportNumber by remember { mutableStateOf(TextFieldValue("")) }
    var TransportDate by remember { mutableStateOf(("")) }
    var TransportName by remember { mutableStateOf(TextFieldValue("")) }


    Dialog(onDismissRequest = { onDismiss() }) {
        Surface(
            shape = RoundedCornerShape(16.dp),
            color = Color.White
        ) {
            Column(
                modifier = Modifier
                    .padding(16.dp)
                    .fillMaxWidth()
            ) {
                Text(
                    text = "Add Return",
                    style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold),
                    modifier = Modifier.padding(bottom = 16.dp)
                )

                AppTextbox(
                    heading = "Return Number",
                    placeholder = "Enter Bank Name",
                    enabled = true,
                    value = ReturnNumber,
                    onValueChange = { ReturnNumber = it }

                    )

                AppTextbox(
                    heading = "Amount",
                    placeholder = "Enter Account Number",
                    enabled = true,
                    value = Amount,
                    onValueChange = { Amount = it },
                    isNumarical = true
                )

                AppDatePicker(
                    label = "Debit Note Date",
                    onDateSelected = {
                        DebitNoteDate = it
                    },
                    selectedDate = DebitNoteDate,
                )

                AppTextbox(
                    heading = "Transport Number",
                    placeholder = "Enter Account Holder Name",
                    enabled = true,
                    value = TransportNumber,
                    onValueChange = { TransportNumber = it }
                    )
                AppDatePicker(
                    label = "Transport Date",
                    onDateSelected = {
                        TransportDate = it
                    },
                    selectedDate = TransportDate,

                )
                AppTextbox(
                    heading = "Transport Name",
                    placeholder = "Enter Account Holder Name",
                    enabled = true,
                    value = TransportName,
                    onValueChange = { TransportName = it }

                )

                Spacer(modifier = Modifier.height(16.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    Button(
                        onClick = { onDismiss() },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color.Black,
                            contentColor = Color.White
                        ),
                        shape = RoundedCornerShape(12.dp),
                        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 8.dp),
                        modifier = Modifier.height(40.dp)
                    ) {
                        Text(
                            text = "Cancel"
                        )
                    }
                    Button(
                        onClick = { onDone(ReturnNumber.text, Amount.text, DebitNoteDate, TransportNumber.text, TransportDate, TransportName.text) },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color.Black,
                            contentColor = Color.White
                        ),
                        shape = RoundedCornerShape(12.dp),
                        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 8.dp),
                        modifier = Modifier.height(40.dp)
                    ) {
                        Text(
                            text = "Done"
                        )
                    }
                }
            }
        }
    }
}
