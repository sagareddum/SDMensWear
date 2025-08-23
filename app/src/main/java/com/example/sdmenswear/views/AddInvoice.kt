package com.example.sdmenswear.views

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.sdmenswear.Model.entity.Invoice
import com.example.sdmenswear.viewModel.MainViewModel
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

@Composable
fun AppStaticBox(
    text: String,
    enabled: Boolean = true,
    height : Int = 64,
    width : Int = 2,
    fontSize : Int = 28,
    onClick : () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
            .height(height.dp)
            .border(
                width = width.dp,
                color = Color(0xFFE0E0E0),
                shape = RoundedCornerShape(12.dp)
            )
            .padding(horizontal = 16.dp, vertical = 16.dp)
            .then(
                if (enabled) Modifier.clickable(
                    onClick = onClick
                )
                else Modifier
            ),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.bodyLarge.copy(
                fontWeight = FontWeight.Bold,
                fontSize = fontSize.sp,
                color = if (enabled) Color.Black else Color.Gray
            )
        )
    }
}

fun getTodayDate(): String {
    val today = Calendar.getInstance().time
    return  SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).format(today)

}


@Composable
fun AddInvoiceScreen(
    navigateToSearchScreen: () -> Unit,
    viewModel: MainViewModel,
    navigateToHomeScreen: () -> Unit
){

    val selectedSupplier by viewModel.selectedSupplier.observeAsState()
    val remainingAmount by viewModel.selectedSupplierRB.observeAsState()
    val invoiceSaved by viewModel.invoiceSaved.observeAsState()

    var invoiceNumber by remember { mutableStateOf(TextFieldValue("")) }
    var invoiceDate by remember { mutableStateOf(getTodayDate()) }
    var amount by remember { mutableStateOf(TextFieldValue("")) }
    var paymentStatus by remember { mutableStateOf(TextFieldValue("pending")) }
    var remainder by remember { mutableStateOf(TextFieldValue("45")) }

    val context = LocalContext.current


    LaunchedEffect(invoiceSaved) {
        if(invoiceSaved == true){
            viewModel.resetInvoiceSaved(false)
            navigateToHomeScreen()
        }
    }


    Scaffold(
        topBar = {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                contentDescription = "Profile",
                modifier = Modifier
                    .padding(WindowInsets.statusBars.asPaddingValues())
                    .padding(16.dp)
                    .clickable {
                        navigateToHomeScreen()
                    }
            )
        }
    ) {
        innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .padding(16.dp)
        ) {

            Text(
                text = "Add Invoice",
                style = MaterialTheme.typography.headlineLarge.copy(
                    fontWeight = FontWeight.Medium,
                    fontSize = 48.sp // Adjusted for better responsiveness
                )
            )
            Spacer(modifier = Modifier.height(16.dp))
            Column(
                modifier = Modifier
                    .shadow(elevation = 4.dp, shape = RoundedCornerShape(12.dp))
                    .clip(RoundedCornerShape(12.dp))
                    .background(Color.White),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {

                AppStaticBox(
                    text =  if (selectedSupplier != null) selectedSupplier!!.Name else "Select Supplier",
                    enabled = true,
                    onClick = {
                        viewModel.loadSuppliers()
                        navigateToSearchScreen()
                    }
                )

                AppTextbox(
                    heading = "Invoice Number",
                    placeholder = "Enter Here",
                    enabled = true,
                    value = invoiceNumber,
                    onValueChange = { invoiceNumber = it }
                )


                AppDatePicker(
                    selectedDate = invoiceDate,
                    onDateSelected = { invoiceDate = it }
                )

                AppTextbox(
                    heading = "Amount",
                    placeholder = "Enter Here",
                    enabled = true,
                    value = amount,
                    onValueChange = { amount = it },
                    isNumarical = true,
                    isAmount = true
                )
                Row {
                    AppTextbox(
                        heading = "Payment Status",
                        placeholder = "Enter Here",
                        enabled = false,
                        value = paymentStatus,
                        modifier = Modifier.weight(1f)
                    )
                    AppTextbox(
                        heading = "Remainder",
                        placeholder = "Enter Here",
                        enabled = true,
                        value = remainder,
                        onValueChange = { remainder = it },
                        modifier = Modifier.weight(1f)
                    )
                }
                Button(
                    onClick = {
                        viewModel.insertInvoice(
                            Invoice(
                                    InvoiceNumber = invoiceNumber.text,
                                    InvoiceDate = invoiceDate,
                                    Amount = formattedAmountToDouble(amount.text),
                                    PaymentStatus = paymentStatus.text,
                                    PaymentReminderDays = remainder.text.toInt(),
                                    SupplierID = selectedSupplier?.SupplierID ?: 0,
                                    SupplierName = selectedSupplier?.Name ?: ""
                            )
                        )
                        viewModel.updateRemainingBalance(
                            supplierId = selectedSupplier?.SupplierID ?: 0,
                            remainingAmount = remainingAmount?.plus(formattedAmountToDouble(amount.text)) ?: 0
                        )
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.Black,
                        contentColor = Color.White
                    ),
                    shape = RoundedCornerShape(12.dp),
                    contentPadding = PaddingValues(horizontal = 20.dp, vertical = 8.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                ) {
                    Text(
                        text = "Add Invoice",
                        style = MaterialTheme.typography.bodyLarge.copy(
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp
                        )
                    )
                }
            }
        }
    }
}
