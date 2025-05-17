package com.example.sdmenswear.views

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.sdmenswear.Model.entity.BankAccount
//import com.example.sdmenswear.Model.entity.EmptyCheck
import com.example.sdmenswear.Model.entity.Invoice
import com.example.sdmenswear.Model.entity.Supplier
import com.example.sdmenswear.viewModel.BankAccountViewModel
//import com.example.sdmenswear.viewModel.EmptyCheckViewModel
import com.example.sdmenswear.viewModel.InvoiceViewModel
import com.example.sdmenswear.viewModel.SearchScreenViewmodel
import com.example.sdmenswear.viewModel.SupplierViewModel

@Composable
fun SearchScreen(
    onBack: () -> Unit,
    viewModel: SearchScreenViewmodel,
    supplierViewModel: SupplierViewModel,
    bankAccountViewModel: BankAccountViewModel,
//    emptyCheckViewModel: EmptyCheckViewModel
) {
    val items by viewModel.items.observeAsState(emptyList())

    var query by remember { mutableStateOf("") }

    // Smart Filtering
    val filteredSuppliers = remember(query, items) {
        if (query.length >= 3) {
            items.filter {
                when (it) {
                    is Supplier -> it.Name.contains(query, ignoreCase = true)
                    is Invoice -> it.InvoiceNumber.contains(query, ignoreCase = true)
                    is BankAccount -> it.BankName.contains(query, ignoreCase = true)
//                    is EmptyCheck -> it.BankName.contains(query , ignoreCase = true)
                    else -> false
                }
            }
        } else emptyList()
    }

    Scaffold(
        containerColor = Color(0xFFF5F5F5),
        topBar = {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                contentDescription = "Back",
                modifier = Modifier
                    .padding(WindowInsets.statusBars.asPaddingValues())
                    .padding(16.dp)
                    .clickable { onBack() }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .padding(horizontal = 16.dp, vertical = 8.dp)
        ) {
            BasicTextField(
                value = query,
                onValueChange = { query = it },
                singleLine = true,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
                    .background(Color(0xFFF0F0F0), shape = RoundedCornerShape(12.dp))
                    .border(width = 2.dp, color = Color.Black, shape = RoundedCornerShape(12.dp))
                    .padding(horizontal = 16.dp, vertical = 16.dp),
                textStyle = MaterialTheme.typography.bodyLarge.copy(
                    fontWeight = FontWeight.Medium,
                    color = Color.Black
                ),
                decorationBox = { innerTextField ->
                    if (query.isEmpty()) {
                        Text(
                            text = "Search...",
                            style = MaterialTheme.typography.bodyLarge.copy(color = Color.Gray)
                        )
                    }
                    innerTextField()
                }
            )

            Spacer(modifier = Modifier.height(8.dp))

            LazyColumn {
                items(filteredSuppliers) { item ->
                    when (item) {
                        is Supplier -> SupplierItem(
                            supplier = item,
                            onBack = onBack,
                            supplierViewModel = supplierViewModel
                        )
                        is Invoice -> InvoiceItem(
                            invoice = item
                        )

                        is BankAccount -> BankAccountItem(
                            x0 = item,
                            bankAccountViewModel = bankAccountViewModel,
                            onBack = onBack
                        )
//                        is EmptyCheck -> EmptyCheckItem(
//                            x0 = item,
//                            emptyCheckViewModel = emptyCheckViewModel,
//                            onBack = onBack
//                        )
                    }
                    HorizontalDivider(thickness = 0.5.dp, color = Color.LightGray)
                }
            }
        }
    }
}

//@Composable
//fun EmptyCheckItem(
//    x0: EmptyCheck,
//    emptyCheckViewModel: EmptyCheckViewModel,
//    onBack: () -> Unit
//) {
//    Column(
//        modifier = Modifier
//            .fillMaxWidth()
//            .padding(vertical = 12.dp)
//            .clickable(
//                onClick = {
//                    emptyCheckViewModel.setSelectedEmptyCheck(x0)
//                    onBack()
//                }
//            )
//
//    ) {
//        Text(
//            text = x0.BankName,
//            style = MaterialTheme.typography.bodyLarge.copy(
//                fontWeight = FontWeight.Bold
//            )
//        )
//        Text(
//            text = x0.AccountNumber,
//            style = MaterialTheme.typography.bodySmall.copy(
//                fontWeight = FontWeight.Medium,
//                color = Color.Gray
//            )
//        )
//    }
//}

@Composable
fun BankAccountItem(
    x0: BankAccount,
    bankAccountViewModel: BankAccountViewModel,
    onBack: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 12.dp)
            .clickable(
                onClick = {
                    bankAccountViewModel.setSelectedBankAccount(x0)
                    onBack()
                }
            )
    ) {
        Text(
            text = x0.BankName,
            style = MaterialTheme.typography.bodyLarge.copy(
                fontWeight = FontWeight.Bold
            )
        )
        Text(
            text = x0.AccountNumber,
            style = MaterialTheme.typography.bodySmall.copy(
                fontWeight = FontWeight.Medium,
                color = Color.Gray
            )
        )
    }
}

@Composable
fun SupplierItem(
    supplier: Supplier,
    supplierViewModel: SupplierViewModel,
    onBack: () -> Unit
) {

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 12.dp)
            .clickable(
                onClick = {
                     supplierViewModel.updateSelectedSupplier(
                        supplierId = supplier.SupplierID
                    )
                    onBack()
                }
            )
    ) {
        Text(
            text = supplier.Name,
            style = MaterialTheme.typography.bodyLarge.copy(
                fontWeight = FontWeight.Bold
            )
        )
        Text(
            text = supplier.City ?: "",
            style = MaterialTheme.typography.bodySmall.copy(
                fontWeight = FontWeight.Medium,
                color = Color.Gray
            )
        )
    }
}

@Composable
fun InvoiceItem(invoice: Invoice) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 12.dp)
    ) {
        Text(
            text = invoice.InvoiceNumber,
            style = MaterialTheme.typography.bodyLarge.copy(
                fontWeight = FontWeight.Bold
            )
        )
        Text(
            text = "Amount: ₹${invoice.Amount}",
            style = MaterialTheme.typography.bodySmall.copy(
                fontWeight = FontWeight.Medium,
                color = Color.Gray
            )
        )
    }
}
