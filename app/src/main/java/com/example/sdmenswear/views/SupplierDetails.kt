package com.example.sdmenswear.views

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.ContentTransform
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.togetherWith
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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.sdmenswear.Model.entity.DebitNote
import com.example.sdmenswear.Model.entity.Invoice
import com.example.sdmenswear.Model.entity.Payment
import com.example.sdmenswear.Model.entity.Supplier
import com.example.sdmenswear.viewModel.MainViewModel


@Composable
fun ToggleButtonRow(
    selectedIndex: Int,
    onSelectedIndexChange: (Int) -> Unit,
    invoiceStateIndex: Int,
    onInvoiceStateIndexChange: (Int) -> Unit
) {
    val baseLabels = listOf("Recent Activity", "Invoices", "Payments", "Returns")
    val invoiceStates = listOf("Invoices", "Pending", "Partially Paid", "Complete")

    LazyRow(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        itemsIndexed(baseLabels) { index, label ->
            val isSelected = index == selectedIndex
            val displayText = if (index == 1 && isSelected) invoiceStates[invoiceStateIndex] else label

            val transitionSpec: AnimatedContentTransitionScope<String>.() -> ContentTransform = {
                slideInVertically { it } + fadeIn() togetherWith
                        slideOutVertically { -it } + fadeOut()
            }

            if (isSelected) {
                Button(
                    onClick = {
                        if (index == 1) {
                            onInvoiceStateIndexChange((invoiceStateIndex + 1) % invoiceStates.size)
                        } else {
                            onSelectedIndexChange(index)
                            onInvoiceStateIndexChange(0)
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
                    AnimatedContent(
                        targetState = displayText,
                        transitionSpec = transitionSpec,
                        label = "TextSwitch"
                    ) { targetText ->
                        Text(text = targetText)
                    }
                }
            } else {
                TextButton(
                    onClick = {
                        onSelectedIndexChange(index)
                        onInvoiceStateIndexChange(0)
                    },
                    modifier = Modifier.height(40.dp),
                    contentPadding = PaddingValues(horizontal = 20.dp, vertical = 8.dp),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text(text = label, color = Color.Black)
                }
            }
        }
    }
}



@Composable
fun SupplierCard(
    supplier : Supplier?,
    navigateToAddEditSupplier : ()-> Unit
) {

    Column{
        Text(
            text = supplier?.Name ?: "",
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
                text = supplier?.City?:"-",
                style = MaterialTheme.typography.bodyMedium.copy(
                    fontWeight = FontWeight.Medium,
                    fontSize = 28.sp,
                    color = Color.DarkGray // slightly darker as requested
                )
            )
            Spacer(modifier = Modifier.weight(1f))
            Button(
                onClick = { navigateToAddEditSupplier() },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Black,
                    contentColor = Color.White
                ),
                shape = RoundedCornerShape(12.dp),
                contentPadding = PaddingValues(horizontal = 20.dp, vertical = 8.dp),
                modifier = Modifier.height(40.dp)
            ) {
                Text(
                    text = "Edit"
                )
            }
        }
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp),
            shape = RoundedCornerShape(16.dp),
            elevation = CardDefaults.cardElevation(8.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color.White
            )
        ) {

            Column(modifier = Modifier.padding(16.dp)) {

                Text(
                    text = "Address",
                    style = MaterialTheme.typography.bodyMedium.copy(
                        fontWeight = FontWeight.Medium,
                        fontSize = 14.sp,
                        color = Color.DarkGray // slightly darker as requested
                    )
                )
                Text(
                    text = supplier?.Address ?: "_",
                    style = MaterialTheme.typography.bodyMedium.copy(
                        fontWeight = FontWeight.Medium,
                        fontSize = 20.sp,
                    )
                )
                Spacer(Modifier.height(8.dp))
                InfoRow("Phone", supplier?.Phone)
            }
        }

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp),
            shape = RoundedCornerShape(16.dp),
            elevation = CardDefaults.cardElevation(8.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color.White
            )
        ) {

            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                InfoRow("Bank", supplier?.BankName)
                InfoRow("Account No.", "**** ${supplier?.BankAccountNumber?.takeLast(4)}")
                InfoRow("Opening Balance", "₹${formatIndianAmount(supplier?.OpeningBalance.toString())}")
                InfoRow("Remaining Amount", "₹${formatIndianAmount(supplier?.RemainingAmount.toString())}")
            }

        }
    }
}


@Composable
fun InfoRow(label: String, value: String?) {
    Row(
        modifier = Modifier
            .fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall.copy(
                color = Color.DarkGray,
                fontWeight = FontWeight.Medium
            )
        )
        Text(
            text = value ?: "-",
            style = MaterialTheme.typography.bodyMedium.copy(
                fontWeight = FontWeight.Normal
            )
        )
    }
}

@Composable
fun SupplierScreen(
    navigateToAddEditSupplier: () -> Unit,
    viewModel: MainViewModel,
    navigateToShowEditInvoice: () -> Unit,
    navigateToSuppliersScreen : ()-> Unit
) {
    val supplier by viewModel.selectedSupplier.observeAsState()
    val invoices by viewModel.invoices.observeAsState(emptyList())
    val payments by viewModel.payments.observeAsState(emptyList())
    val returns by viewModel.returns.observeAsState(emptyList())

    var selectedIndex by remember { mutableStateOf(0) }
    var invoiceStateIndex by remember { mutableStateOf(0) }

    LaunchedEffect(supplier?.SupplierID) {
        supplier?.SupplierID?.let { viewModel.refreshInvoices(it) }
        supplier?.SupplierID?.let { viewModel.getInvoicesForSupplier(it) }
        supplier?.SupplierID?.let { viewModel.getPaymentsForSupplier(it) }
        supplier?.SupplierID?.let { viewModel.getReturnsForSupplier(it) }
    }

    Scaffold(
        containerColor = Color.White,
        topBar = {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                contentDescription = "Profile",
                modifier = Modifier
                    .padding(WindowInsets.statusBars.asPaddingValues())
                    .padding(16.dp)
                    .clickable {
                        navigateToSuppliersScreen()
                    }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .padding(16.dp)
        ) {
            SupplierCard(
                supplier = supplier,
                navigateToAddEditSupplier = navigateToAddEditSupplier
            )

            Spacer(modifier = Modifier.height(8.dp))

            ToggleButtonRow(
                selectedIndex = selectedIndex,
                onSelectedIndexChange = { selectedIndex = it },
                invoiceStateIndex = invoiceStateIndex,
                onInvoiceStateIndexChange = { invoiceStateIndex = it }
            )

            Spacer(modifier = Modifier.height(8.dp))

            when (selectedIndex) {
                0 -> { // Recent Activity
                    val recentItems = (invoices.map { it to it.InvoiceDate } +
                            payments.map { it to it.PaymentDate }
                            + returns.map { it to it.DebitNoteDate }
                            )
                        .sortedByDescending { (_, date) -> date }
                        .take(7)

                    if( recentItems.isEmpty()) {
                            EmptyContent(
                                description = "No Recent Activity Found",
                                type = "Recent Activity",
                                isButtonReq = false
                            )
                    }
                    else{
                        LazyColumn(
                            modifier = Modifier.background(
                                color = Color.White
                            )
                        ) {
                            items(recentItems) { (item, _) ->
                                when (item) {
                                    is Invoice -> InvoiceCard(
                                        invoice = item,
                                        onClick = {
                                            viewModel.updateSelectedInvoice(item)
                                            navigateToShowEditInvoice()
                                        }
                                    )
                                    is Payment -> SwipeToDeleteContainer(onDelete = {
                                        viewModel.updateRemainingBalance(
                                            supplierId = supplier?.SupplierID ?: 0,
                                            remainingAmount = supplier?.RemainingAmount?.plus(item.Amount) ?: 0
                                        )
                                        viewModel.deletePayment(item)
                                        viewModel.updateSelectedSupplier(supplierId = supplier?.SupplierID)
                                    }) {
                                        PaymentCard1(
                                            payment = item,
                                            onClick = { }
                                        )
                                    }
                                    is DebitNote -> SwipeToDeleteContainer(onDelete = {
                                        viewModel.updateRemainingBalance(
                                            supplierId = supplier?.SupplierID ?: 0,
                                            remainingAmount = supplier?.RemainingAmount?.plus(item.Amount) ?: 0
                                        )
                                        viewModel.deleteDebitNote(item)
                                        viewModel.updateSelectedSupplier(supplierId = supplier?.SupplierID)
                                    }) {
                                        ReturnCard(debitNote = item, onClick = { })
                                    }
                                }
                            }
                        }
                    }
                }

                1 -> { // Invoices

                    if(invoices.isEmpty()){
                        EmptyContent(
                            description = "No Invoices Found",
                            isButtonReq = false
                        )
                    }
                    else{
                        val filteredInvoices = when (invoiceStateIndex) {
                            1 -> invoices.filter { it.PaymentStatus.equals("Pending", ignoreCase = true) }
                            2 -> invoices.filter { it.PaymentStatus.equals("Partially Paid", ignoreCase = true) }
                            3 -> invoices.filter { it.PaymentStatus.equals("Complete", ignoreCase = true) }
                            else -> invoices
                        }
                        LazyColumn(
                            modifier = Modifier.background(
                                color = Color.White
                            )
                        ) {
                            if(filteredInvoices.isEmpty()){
                                item {
                                    val description = when (invoiceStateIndex) {
                                        1 -> "No Pending Invoices Found"
                                        2 -> "No Partially Paid Invoices Found"
                                        3 -> "No Complete Invoices Found"
                                        else -> "No Invoices Found"
                                    }
                                    EmptyContent(
                                        description = description,
                                        isButtonReq = false
                                    )
                                }
                            }
                            else {
                                items(filteredInvoices) { invoice ->
                                    InvoiceCard(invoice = invoice) {
                                        viewModel.updateSelectedInvoice(invoice)
                                        navigateToShowEditInvoice()
                                    }
                                }
                            }
                        }
                    }
                }

                2 -> { // Payments

                    if(payments.isEmpty()){
                        EmptyContent(
                            description = "No Payments Found",
                            type = "Payments",
                            isButtonReq = false
                        )
                    }
                    else{
                        LazyColumn(
                            modifier = Modifier.background(
                                color = Color.White
                            )
                        ) {
                            items(payments) { payment ->
                                SwipeToDeleteContainer(onDelete = {
                                    viewModel.updateRemainingBalance(
                                        supplierId = supplier?.SupplierID ?: 0,
                                        remainingAmount = supplier?.RemainingAmount?.plus(payment.Amount) ?: 0
                                    )
                                    viewModel.deletePayment(payment)
                                    viewModel.updateSelectedSupplier(supplierId = supplier?.SupplierID)
                                }) {
                                    PaymentCard1(
                                        payment = payment,
                                        onClick = { }
                                    )
                                }
                            }
                        }
                    }
                }

                3 -> {
                    if(returns.isEmpty()){
                        EmptyContent(
                            description = "No Returns Found",
                            type = "Returns",
                            isButtonReq = false
                        )
                    }
                    else{
                        LazyColumn(
                            modifier = Modifier.background(
                                color = Color.White
                            )
                        ) {
                            items(returns) { returnitem ->
                                SwipeToDeleteContainer(onDelete = {
                                    viewModel.updateRemainingBalance(
                                        supplierId = supplier?.SupplierID ?: 0,
                                        remainingAmount = supplier?.RemainingAmount?.plus(returnitem.Amount) ?: 0
                                    )
                                    viewModel.deleteDebitNote(returnitem)
                                    viewModel.updateSelectedSupplier(supplierId = supplier?.SupplierID)
                                }) {
                                    ReturnCard(
                                        debitNote = returnitem,
                                        onClick = { }
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
