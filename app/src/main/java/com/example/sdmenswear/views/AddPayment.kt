package com.example.sdmenswear.views

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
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
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.collectAsState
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.sdmenswear.Model.entity.Payment
import com.example.sdmenswear.viewModel.MainViewModel

@Composable
fun PaymentModeSelector(
    selectedMode: String?,
    onModeSelected: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val options = listOf("Online", "Check")

    Row(
        modifier = modifier
            .padding(top = 16.dp, start = 16.dp, end = 16.dp)
            .border(
                width = 1.dp,
                color = Color(0xFFE0E0E0),
                shape = RoundedCornerShape(12.dp)
            )
            .clip(RoundedCornerShape(12.dp))
            .background(Color.White)
    ) {
        options.forEach { mode ->
            val isSelected = mode == selectedMode

            Box(
                modifier = Modifier
                    .weight(1f)
                    .padding(8.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(if (isSelected) Color.Black else Color.Transparent)
                    .clickable { onModeSelected(mode) },
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = mode,
                    style = MaterialTheme.typography.bodyLarge.copy(
                        fontWeight = FontWeight.Bold,
                        color = if (isSelected) Color.White else Color.Black
                    ),
                    modifier = Modifier.padding(8.dp)
                )
            }
        }
    }
}



@Composable
fun AddPaymentScreen(
    viewModel: MainViewModel,
    navigateToSearchScreen : () -> Unit,
    navigateToHomeScreen: () -> Unit
){

    var paymentDate by remember { mutableStateOf(getTodayDate()) }
    var amount by remember { mutableStateOf(TextFieldValue("")) }
    var checkNumber by remember { mutableStateOf(TextFieldValue("")) }

    val type by viewModel.selectedPaymentModeType.observeAsState()
    val bankAccount by viewModel.selectedBankAccount.observeAsState()
    val remainingAmount by viewModel.selectedSupplierRB.observeAsState()
    val supplier by viewModel.selectedSupplier.observeAsState()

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
                text = "Add Payment",
                style = MaterialTheme.typography.headlineLarge.copy(
                    fontWeight = FontWeight.Medium,
                    fontSize = 48.sp
                )
            )
            Spacer(modifier = Modifier.height(16.dp))
            Column(
                modifier = Modifier
                    .shadow(elevation = 4.dp, shape = RoundedCornerShape(12.dp))
                    .clip(RoundedCornerShape(12.dp))
                    .background(Color.White)
            ) {

                AppStaticBox(
                    text = if(supplier != null) supplier!!.Name else "Select Supplier",
                    enabled = true,
                    onClick = {
                        viewModel.loadSuppliers()
                        navigateToSearchScreen()
                    }
                )

                AppDatePicker(
                    label = "Select Date",
                    selectedDate = paymentDate,
                    onDateSelected = {
                        paymentDate = it
                    }
                )
                PaymentModeSelector(
                    selectedMode = type,
                    onModeSelected = {
                        viewModel.updateSelectedPaymentMode(it)
                    }
                )

                AppStaticBox(
                    text = if(bankAccount != null){
                        bankAccount!!.BankName
                    }
                    else{
                        "Select Bank Account"
                    },
                    enabled = true,
                    fontSize = 20,
                    height = 52,
                    onClick = {
                        viewModel.loadCards()
                        navigateToSearchScreen()
                    }
                )
                if(type == "Check"){
                    AppTextbox(
                        heading = "Check Number",
                        placeholder = "Enter Here",
                        enabled = true,
                        value = checkNumber,
                        onValueChange = { checkNumber = it }
                    )
                }

                AppTextbox(
                    heading = "Amount",
                    placeholder = "Enter Here",
                    enabled = true,
                    value = amount,
                    onValueChange = { amount = it },
                    isAmount = true,
                    isNumarical = true
                )

                Button(
                    onClick = {
                        val supplierId = viewModel.selectedSupplier.value?.SupplierID
                        val amountValue = formattedAmountToDouble(amount.text)

                        // Basic validation
                        if (supplierId == null) {
                            // Show a snackbar, toast, or some validation error

                            return@Button
                        }

                        if (amountValue <= 0) {

                            return@Button
                        }
                        val selectedBankAccountId = viewModel.selectedBankAccount.value?.BankAccountID

                        if (selectedBankAccountId == null) {

                            return@Button
                        }

                        viewModel.addPayment(
                            Payment(
                                SupplierID = supplierId,
                                PaymentDate = paymentDate,
                                PaymentMode = type?:"Office",
                                Amount = amountValue,
                                BankAccountID = selectedBankAccountId,
                                CheckNo = if (type == "Check") checkNumber.text else null,
                                SupplierName = supplier?.Name ?: "",
                                BankName = bankAccount?.BankName ?: ""
                            )
                        )
                        viewModel.updateRemainingBalance(
                            supplierId = supplierId,
                            remainingAmount = remainingAmount?.minus(amountValue) ?: 0
                        )
                        navigateToHomeScreen()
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
                        text = "Make Payment",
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