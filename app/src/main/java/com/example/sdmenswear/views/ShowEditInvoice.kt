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
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.sdmenswear.Model.entity.DebitNote
import com.example.sdmenswear.Model.entity.Invoice
import com.example.sdmenswear.viewModel.InvoiceViewModel
import com.example.sdmenswear.viewModel.SupplierViewModel


@Composable
fun ShowEditInvoive(
    viewModel : InvoiceViewModel,
    supplierViewModel: SupplierViewModel
) {

    val selectedInvoice by viewModel.selectedInvoice.observeAsState()
    val selectedSupplier by supplierViewModel.selectedSupplier.observeAsState()

    LaunchedEffect(Unit) {
        supplierViewModel.updateSelectedSupplier(
            supplierId = selectedInvoice?.SupplierID
        )
    }

    var invNumber by remember { mutableStateOf(TextFieldValue(selectedInvoice?.InvoiceNumber?:"")) }
    var invDate by remember { mutableStateOf(selectedInvoice?.InvoiceDate?:getTodayDate()) }
    var invAmount by remember { mutableStateOf(TextFieldValue(selectedInvoice?.Amount.toString())) }
    var invStatus by remember { mutableStateOf(selectedInvoice?.PaymentStatus) }

    var editState by remember { mutableStateOf(false) }
    var showdilogue by remember { mutableStateOf(false) }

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
                .padding(16.dp)
        ) {

            Text(
                text = selectedSupplier?.Name ?: "",
                style = MaterialTheme.typography.bodyLarge.copy(
                    fontWeight = FontWeight.Bold,
                    fontSize = 42.sp
                )
            )
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = selectedSupplier?.City ?: "",
                    style = MaterialTheme.typography.bodyMedium.copy(
                        fontWeight = FontWeight.Medium,
                        fontSize = 28.sp,
                        color = Color.DarkGray // slightly darker as requested
                    )
                )
                Spacer(modifier = Modifier.weight(1f))
                Button(
                    onClick = {
                        if(editState){
                            viewModel.updateInvoice(
                                Invoice(
                                    InvoiceID = selectedInvoice?.InvoiceID ?: 0,
                                    InvoiceNumber = invNumber.text,
                                    InvoiceDate = invDate,
                                    Amount = invAmount.text.toDouble(),
                                    PaymentStatus = invStatus?:"",
                                    SupplierID = selectedSupplier?.SupplierID ?: 0
                                )
                            )
                        }
                        editState = !editState
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.Black,
                        contentColor = Color.White
                    ),
                    shape = RoundedCornerShape(12.dp),
                    contentPadding = PaddingValues(horizontal = 20.dp, vertical = 8.dp),
                    modifier = Modifier.height(32.dp)
                ) {
                    Text(
                        text = if (editState) "Save" else "Edit"
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Column(
                modifier = Modifier
                    .shadow(elevation = 4.dp, shape = RoundedCornerShape(12.dp))
                    .clip(RoundedCornerShape(12.dp))
                    .background(Color.White),
                verticalArrangement = Arrangement.spacedBy(4.dp),
            ) {
                Spacer(modifier = Modifier.height(16.dp))

                AppTextbox(
                    heading = "INV Number",
                    placeholder = "Enter number",
                    enabled = editState,
                    value = invNumber,
                    onValueChange = { invNumber = it }
                )
                AppDatePicker(
                    label = "Select Date",
                    selectedDate = "12/02/2023",
                    onDateSelected = {
                        invDate = it
                    },

                )
                AppTextbox(
                    heading = "Amount",
                    placeholder = "Enter Amount",
                    enabled = editState,
                    value = invAmount,
                    onValueChange = { invAmount = it }
                )
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Payment",
                        style = MaterialTheme.typography.bodyLarge.copy(
                            fontWeight = FontWeight.Bold,
                            fontSize = 20.sp
                        )
                    )
                    Spacer(modifier = Modifier.weight(1f))
                    Text(
                        text = invStatus?:"",
                        style = MaterialTheme.typography.bodyLarge.copy(
                            fontWeight = FontWeight.Normal,
                            color = Color.Blue,
                            fontSize = 20.sp
                        )
                    )
                }

            }

            Button(
                onClick = {
                    showdilogue = true
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Black,
                    contentColor = Color.White
                ),
                shape = RoundedCornerShape(12.dp),
                contentPadding = PaddingValues(horizontal = 20.dp, vertical = 8.dp),
                modifier = Modifier.fillMaxWidth()
                    .padding(16.dp)
            ) {
                Text(
                    text = "Add Return",
                    style = MaterialTheme.typography.bodyLarge.copy(
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp
                    )
                )
            }
            if(showdilogue){
                AddEditReturnDialog(
                    onDismiss = { showdilogue = false },
                    onDone = { returnNumber, amount, debitNoteDate, transportNumber, transportDate, transportName ->
                        viewModel.insertDebitNote(
                            DebitNote(
                                ReturnNumber = returnNumber,
                                Amount = amount.toDouble(),
                                DebitNoteDate = debitNoteDate,
                                InvoiceID = selectedInvoice?.InvoiceID ?: 0,
                                TransportNumber = transportNumber,
                                TransportDate = transportDate,
                                TransportName = transportName
                            )
                        )
                    }
                )
            }

        }
    }
}
