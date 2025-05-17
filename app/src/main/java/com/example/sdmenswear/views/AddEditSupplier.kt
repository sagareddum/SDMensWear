package com.example.sdmenswear.views

import androidx.compose.foundation.background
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
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableDoubleStateOf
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
import com.example.sdmenswear.Model.entity.Supplier
import com.example.sdmenswear.viewModel.SupplierViewModel

@Composable
fun SupplierDetailsScreen(
    viewModel: SupplierViewModel
) {
    val supplier by viewModel.selectedSupplier.observeAsState(null)
    var name by remember { mutableStateOf(TextFieldValue(supplier?.Name ?: "")) }
    var address by remember { mutableStateOf(TextFieldValue(supplier?.Address ?: "")) }
    var city by remember { mutableStateOf(TextFieldValue(supplier?.City ?: "")) }
    var phone by remember { mutableStateOf(TextFieldValue(supplier?.Phone ?: "")) }
    var openingBalance by remember { mutableStateOf(TextFieldValue(supplier?.OpeningBalance?.toString() ?: "")) }
    var remainingAmount by remember { mutableStateOf(TextFieldValue(supplier?.RemainingAmount?.toString() ?: "")) }
    var bankName by remember { mutableStateOf(TextFieldValue(supplier?.BankName ?: "")) }
    var bankAccountNumber by remember { mutableStateOf(TextFieldValue(supplier?.BankAccountNumber ?: "")) }




    Scaffold(
        containerColor = Color(0xFFF5F5F5),
        topBar = {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                contentDescription = "Back",
                modifier = Modifier
                    .padding(WindowInsets.statusBars.asPaddingValues())
                    .padding(16.dp)
            )
        }
    ) { innerPadding ->

        LazyColumn(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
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
                                        OpeningBalance = openingBalance.text.toDouble(),
                                        RemainingAmount = remainingAmount.text.toDouble(),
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
                                        OpeningBalance = openingBalance.text.toDouble(),
                                        RemainingAmount = remainingAmount.text.toDouble(),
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
                        isNumarical = true
                    )
                    AppTextbox(
                        heading = "Opening Balance",
                        placeholder = "Enter Opening Balance",
                        enabled = true,
                        value = openingBalance,
                        onValueChange = { openingBalance = it },
                        isNumarical = true
                    )
                    AppTextbox(
                        heading = "Remaining Amount",
                        placeholder = "Enter Remaining Amount",
                        enabled = true,
                        value = remainingAmount,
                        onValueChange = { remainingAmount = it },
                        isNumarical = true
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


