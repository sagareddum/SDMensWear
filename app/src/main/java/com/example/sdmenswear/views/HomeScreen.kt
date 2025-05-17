package com.example.sdmenswear.views

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.sdmenswear.viewModel.BankAccountViewModel
import com.example.sdmenswear.viewModel.InvoiceViewModel
import com.example.sdmenswear.viewModel.SupplierViewModel

@Composable
fun Greeting(
    navigatetoProfile: () -> Unit
){
    Column(
        modifier = Modifier.fillMaxWidth()
            .padding(16.dp),
    ) {
        Row {
            Text(
                text = "Monday, 26 February",
                modifier = Modifier.padding(4.dp),
                style = MaterialTheme.typography.bodyMedium.copy(
                    fontWeight = FontWeight.Normal
                )
            )
            Spacer(Modifier.weight(1f))
            Surface(
                shape = CircleShape,
                color = Color(0xFFe5eff4),
                tonalElevation = 4.dp, // subtle shadow
                shadowElevation = 4.dp, // for Material 3
                modifier = Modifier.size(36.dp)
                    .clickable {
                        navigatetoProfile()
                    }
            ) {
                Icon(
                    imageVector = Icons.Outlined.Person,
                    contentDescription = "Profile",
                    modifier = Modifier.padding(4.dp),
                    tint = Color.Black
                )
            }

        }
        Text(
            text = "Good Morning, John",
            style = MaterialTheme.typography.bodyLarge.copy(
                fontWeight = FontWeight.Medium,
                fontSize = 32.sp
            )
        )
    }
}



@Composable
fun HomeScreen(
    innerPadding: PaddingValues,
    navigateToProfile: () -> Unit,
    navigateToSuppliers: () -> Unit,
    navigateToShowEditInvoice: () -> Unit,
    navigateToAddInvoice: () -> Unit,
    navigateToAddPayment: () -> Unit,
    invoiceViewModel: InvoiceViewModel,
    supplierViewModel: SupplierViewModel,
    bankAccountViewModel: BankAccountViewModel
){

    LaunchedEffect(Unit) {
        supplierViewModel.updateSelectedSupplier(null)
        invoiceViewModel.updateSelectedInvoice(null)
        bankAccountViewModel.setSelectedBankAccount(null)
    }
    LazyColumn(
        modifier = Modifier
            .padding(innerPadding)
            .fillMaxSize()
            .background(
                color = Color.White
            )
    ) {

        item {
            Greeting(
                navigatetoProfile = navigateToProfile
            )
        }
        item {
            RemainderCard()
        }

        item {

            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ){
                Row(
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    NavCard(
                        title = "Suppliers",
                        icon = Icons.Outlined.Person,
                        modifier = Modifier.weight(1f),
                        onClick = navigateToSuppliers
                    )
                    NavCard(
                        title = "Invoices",
                        icon = Icons.Outlined.Person,
                        modifier = Modifier.weight(1f),
                        onClick = {
                            supplierViewModel.updateSelectedSupplier(null)
                            navigateToAddInvoice()
                        }
                    )
                }

                Row(
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    NavCard(
                        title = "Payments",
                        icon = Icons.Outlined.Person,
                        modifier = Modifier.weight(1f),
                        onClick = {
                            navigateToAddPayment()
                        }
                    )
                    NavCard(
                        title = "Returns",
                        icon = Icons.Outlined.Person,
                        modifier = Modifier.weight(1f),
                        onClick = {}
                    )
                }

            }
        }

        item {
            Text(
                text = "RECENT ACTIVITY",
                modifier = Modifier.padding(start = 16.dp),
                style = MaterialTheme.typography.bodyLarge.copy(
                    fontWeight = FontWeight.Bold
                )
            )
        }
        item {
            RecentActivity(
                onClick = {
                    navigateToShowEditInvoice()
                }
            )
            RecentActivity()
            RecentActivity()
            RecentActivity()
        }

    }
}
