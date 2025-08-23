package com.example.sdmenswear.views

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.sdmenswear.Model.entity.DebitNote
import com.example.sdmenswear.Model.entity.Invoice
import com.example.sdmenswear.viewModel.MainViewModel
import kotlinx.coroutines.launch


@Composable
fun ShowEditInvoice(
    viewModel : MainViewModel,
    navigateToSupplierDetailsScreen: () -> Unit,
    onAndroidBackClicked: () -> Unit
) {

    val selectedInvoice by viewModel.selectedInvoice.observeAsState()
    val selectedSupplier by viewModel.selectedSupplier.observeAsState()
    val returns by viewModel.returns.observeAsState(emptyList())
    val remainingBalance by viewModel.selectedSupplierRB.observeAsState()
    val invoiceSaved by viewModel.invoiceSaved.observeAsState()

    LaunchedEffect(invoiceSaved) {
        if(invoiceSaved == true){
            viewModel.resetInvoiceSaved(false)
            navigateToSupplierDetailsScreen()
//            onAndroidBackClicked()

        }
    }

    LaunchedEffect(Unit) {
        viewModel.updateSelectedSupplier(
            supplierId = selectedInvoice?.SupplierID
        )
        viewModel.getReturnsForInvoice(selectedInvoice?.InvoiceID ?: 0)
    }

    var invNumber by remember { mutableStateOf(TextFieldValue(selectedInvoice?.InvoiceNumber?:"")) }
    var invDate by remember { mutableStateOf(selectedInvoice?.InvoiceDate?:getTodayDate()) }
    var invAmount by remember { mutableStateOf(TextFieldValue(selectedInvoice?.Amount.toString())) }
    val invAmt = selectedInvoice?.Amount
    val invStatus by remember { mutableStateOf(selectedInvoice?.PaymentStatus) }

    var editState by remember { mutableStateOf(false) }
    var showdilogue by remember { mutableStateOf(false) }

    val coroutineScope = rememberCoroutineScope()

    Scaffold(
        topBar = {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                contentDescription = "Profile",
                modifier = Modifier
                    .padding(WindowInsets.statusBars.asPaddingValues())
                    .padding(16.dp)
                    .clickable {
//                        navigateToSupplierDetailsScreen()
                        onAndroidBackClicked()
                    }
            )
        },
        bottomBar = {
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
                modifier = Modifier
                    .fillMaxWidth()
                    .navigationBarsPadding()
                    .padding(horizontal = 16.dp, vertical = 2.dp)
            ) {
                Text(
                    text = "Add Return",
                    style = MaterialTheme.typography.bodyLarge.copy(
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp
                    )
                )
            }
        }
    ) { innerPadding ->

        LazyColumn(
            modifier = Modifier
                .padding(innerPadding)
                .padding(16.dp)
        ) {
            item {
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
                            if (editState) {
                                viewModel.updateInvoice(
                                    Invoice(
                                        InvoiceID = selectedInvoice?.InvoiceID ?: 0,
                                        InvoiceNumber = invNumber.text,
                                        InvoiceDate = invDate,
                                        Amount = formattedAmountToDouble(invAmount.text),
                                        PaymentStatus = invStatus ?: "",
                                        SupplierID = selectedSupplier?.SupplierID ?: 0,
                                        SupplierName = selectedSupplier?.Name ?: ""
                                    )
                                )
                                viewModel.updateRemainingBalance(
                                    supplierId = selectedSupplier?.SupplierID ?: 0,
                                    remainingAmount = (remainingBalance?.minus(invAmt!!) ?: 0) + formattedAmountToDouble(invAmount.text)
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
                        onValueChange = { invAmount = it },
                        isAmount = true,
                        isNumarical = true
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
                            text = invStatus ?: "",
                            style = MaterialTheme.typography.bodyLarge.copy(
                                fontWeight = FontWeight.Normal,
                                color = statusColors[invStatus?.lowercase()] ?: Color.Gray,
                                fontSize = 20.sp
                            )
                        )
                    }

                }
            }
            
            item { 
                Spacer(modifier = Modifier.height(16.dp))
            }

            if(returns.isNotEmpty()){
                item {
                    Surface(
                        color = Color.Black,
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier
                            .padding(vertical = 16.dp),
                    ) {
                        Text(
                            text = "Returns",
                            color = Color.White,
                            modifier = Modifier
                                .padding(horizontal = 20.dp, vertical = 8.dp)
                        )
                    }
                }
                items(returns){ debitNote ->
                    SwipeToDeleteContainer(onDelete = {
                        viewModel.updateRemainingBalance(
                            supplierId = selectedSupplier?.SupplierID ?: 0,
                            remainingAmount = selectedSupplier?.RemainingAmount?.plus(debitNote.Amount) ?: 0
                        )
                        viewModel.deleteDebitNote(debitNote)
                        viewModel.updateSelectedSupplier(supplierId = selectedSupplier?.SupplierID)
                    }) {
                        ReturnCard(
                            debitNote = debitNote,
                            onClick = { }
                        )
                    }
                }
            }
            else{
                item {
                    EmptyContent(
                        description = "No Returns Found",
                        isButtonReq = false,
                    )
                }
            }

        }

        if(showdilogue){
            AddEditReturnDialog(
                onDismiss = { showdilogue = false },
                onDone = { returnNumber, amount, debitNoteDate, transportNumber, transportDate, transportName ->
                        coroutineScope.launch {
                            viewModel.insertDebitNote(
                                DebitNote(
                                    ReturnNumber = returnNumber,
                                    Amount = formattedAmountToDouble(amount),
                                    DebitNoteDate = debitNoteDate,
                                    InvoiceID = selectedInvoice?.InvoiceID ?: 0,
                                    TransportNumber = transportNumber,
                                    TransportDate = transportDate,
                                    TransportName = transportName,
                                    SupplierName = selectedSupplier?.Name ?: ""
                                )
                            )
                            showdilogue = false
                            viewModel.updateRemainingBalance(
                                supplierId = selectedSupplier?.SupplierID ?: 0,
                                remainingAmount = remainingBalance?.minus(formattedAmountToDouble(amount)) ?: 0
                            )
                        }

                }
            )
        }
    }
}
