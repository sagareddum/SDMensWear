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
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.lazy.LazyColumn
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.sdmenswear.Model.entity.Supplier
import com.example.sdmenswear.viewModel.MainViewModel

@Composable
fun SupplierDetailsScreen(
    viewModel: MainViewModel,
    navigateToSuppliersScreen: () -> Unit
) {
    val supplier by viewModel.selectedSupplier.observeAsState(null)
    var name by remember { mutableStateOf(TextFieldValue(supplier?.Name ?: "")) }
    var address by remember { mutableStateOf(TextFieldValue(supplier?.Address ?: "")) }
    var city by remember { mutableStateOf(TextFieldValue(supplier?.City ?: "")) }
    var phone by remember { mutableStateOf(TextFieldValue(supplier?.Phone ?: "")) }
    var openingBalance by remember { mutableStateOf(TextFieldValue(supplier?.OpeningBalance?.toString()?.let { formatIndianAmount(it) } ?: "")) }
    var bankName by remember { mutableStateOf(TextFieldValue(supplier?.BankName ?: "")) }
    var bankAccountNumber by remember { mutableStateOf(TextFieldValue(supplier?.BankAccountNumber ?: "")) }

    val openingBalanceDouble by viewModel.selectedSupplierOB.observeAsState()
    val remainingBalanceDouble by viewModel.selectedSupplierRB.observeAsState()
    val supplierSaved by viewModel.supplierSaved.observeAsState()



    LaunchedEffect(supplierSaved) {
        if(supplierSaved == true){
            viewModel.resetSupplierSaved()
            navigateToSuppliersScreen()
        }
    }

    Scaffold(
        topBar = {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                contentDescription = "Back",
                modifier = Modifier
                    .padding(WindowInsets.statusBars.asPaddingValues())
                    .padding(16.dp)
                    .clickable {
                        navigateToSuppliersScreen()
                    }
            )
        }
    ) { innerPadding ->

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .imePadding()
        ) {
            item {
                // Header
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    verticalAlignment = Alignment.Bottom,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column {
                        Text(
                            text = "Supplier",
                            style = MaterialTheme.typography.headlineLarge.copy(
                                fontWeight = FontWeight.Medium,
                                fontSize = 48.sp
                            )
                        )
                        Text(
                            text = "Details",
                            style = MaterialTheme.typography.headlineLarge.copy(
                                fontWeight = FontWeight.Medium,
                                fontSize = 48.sp
                            )
                        )
                    }

                    Button(
                        onClick = {
                            if (supplier != null) {
                                viewModel.updateSupplier(
                                    Supplier(
                                        SupplierID = supplier!!.SupplierID,
                                        Name = name.text,
                                        Address = address.text,
                                        City = city.text,
                                        Phone = phone.text,
                                        OpeningBalance = formattedAmountToDouble(openingBalance.text),
                                        RemainingAmount = (
                                                remainingBalanceDouble?.plus(
                                                    formattedAmountToDouble(openingBalance.text)) ?: 0
                                                ) - openingBalanceDouble!!,
                                        BankName = bankName.text,
                                        BankAccountNumber = bankAccountNumber.text
                                    )
                                )
                            }
                            else{
                                viewModel.insertSupplier(
                                    Supplier(
                                        Name = name.text,
                                        Address = address.text,
                                        City = city.text,
                                        Phone = phone.text,
                                        OpeningBalance = formattedAmountToDouble(openingBalance.text),
                                        RemainingAmount = formattedAmountToDouble(openingBalance.text),
                                        BankName = bankName.text,
                                        BankAccountNumber = bankAccountNumber.text
                                    )
                                )
                            }
                        },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color.Black,
                            contentColor = Color.White
                        ),
                        shape = RoundedCornerShape(12.dp),
                        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 8.dp),
                        modifier = Modifier.height(40.dp)
                    ) {
                        Text(text = "Done")
                    }
                }
            }

            item {
                Spacer(modifier = Modifier.height(16.dp))
            }

            item {
                Column(
                    modifier = Modifier
                        .padding(horizontal = 16.dp)
                        .shadow(elevation = 4.dp, shape = RoundedCornerShape(12.dp))
                        .clip(RoundedCornerShape(12.dp))
                        .background(Color.White)
                        .padding(vertical = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {

                    AppTextbox(
                        heading = "Name",
                        placeholder = "Enter Supplier Name",
                        enabled = true,
                        value = name,
                        onValueChange = { name = it }
                    )
                    AppTextbox(
                        heading = "Address",
                        placeholder = "Enter Address",
                        enabled = true,
                        value = address,
                        onValueChange = { address = it }
                    )
                    AppTextbox(
                        heading = "City",
                        placeholder = "Enter City",
                        enabled = true,
                        value = city,
                        onValueChange = { city = it }
                    )
                    AppTextbox(
                        heading = "Phone",
                        placeholder = "Enter Phone",
                        enabled = true,
                        value = phone,
                        onValueChange = { phone = it },
                        isPhoneNumber = true
                    )
                    AppTextbox(
                        heading = "Opening Balance",
                        placeholder = "Enter Opening Balance",
                        enabled = true,
                        value = openingBalance,
                        onValueChange = { openingBalance = it },
                        isNumarical = true,
                        isAmount = true
                    )

                    AppTextbox(
                        heading = "Bank Name",
                        placeholder = "Enter Bank Name",
                        enabled = true,
                        value = bankName,
                        onValueChange = { bankName = it }
                    )
                    AppTextbox(
                        heading = "Bank Account Number",
                        placeholder = "Enter Account Number",
                        enabled = true,
                        value = bankAccountNumber,
                        onValueChange = { bankAccountNumber = it },
                        isNumarical = true,
                        isBankAccount = true
                    )

                }
            }

            item {
                Spacer(modifier = Modifier.height(32.dp))
            }
        }
    }
}
