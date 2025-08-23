package com.example.sdmenswear.views

import android.util.Log
import android.widget.Toast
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.sdmenswear.R
import com.example.sdmenswear.viewModel.MainViewModel
import com.example.sdmenswear.viewModel.RecentActivityItem

@Composable
fun Greeting(
    navigatetoProfile: () -> Unit,
    greeeting : String,
    formattedDate : String
){
    Column(
        modifier = Modifier.fillMaxWidth()
    ) {
        Row {
            Text(
                text = formattedDate,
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
                modifier = Modifier
                    .padding(top = 2.dp)
                    .size(36.dp)
                    .clickable {
                        navigatetoProfile()
                    }
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.bank),
                    contentDescription = "Profile",
                    modifier = Modifier.padding(8.dp),
                    tint = Color.Black
                )
            }

        }
        Text(
            text = greeeting,
            style = MaterialTheme.typography.bodyLarge.copy(
                fontWeight = FontWeight.Medium,
                fontSize = 32.sp,
                lineHeight = 40.sp
            )
        )
    }
}



@Composable
fun HomeScreen(
    innerPadding: PaddingValues,
    navigateToBankDetails: () -> Unit,
    navigateToSuppliers: () -> Unit,
    navigateToShowEditInvoice: () -> Unit,
    navigateToAddInvoice: () -> Unit,
    navigateToAddPayment: () -> Unit,
    navigateToPendingInvoices: () -> Unit,
    viewModel: MainViewModel,
){

    val recentActivity by viewModel.recentActivity.observeAsState(emptyList())
    val greeting by viewModel.greeting.observeAsState()
    val formattedDate by viewModel.formattedDate.observeAsState()
    val haveSuppliers by viewModel.haveSuppliers.observeAsState()
    val haveBankAccounts by viewModel.haveBankAccounts.observeAsState()
    val pendingInvoicesCount by viewModel.pendingInvoicesCount.observeAsState(0)

    val context = LocalContext.current

    LaunchedEffect(Unit) {
        viewModel.loadRecentActivity()
        viewModel.loadPendingInvoicesDueWithin10Days()
        viewModel.updateSelectedSupplier(null)
        viewModel.updateSelectedInvoice(null)
        viewModel.setSelectedBankAccount(null)
        viewModel.updateSelectedPaymentMode("Online")
    }

    Log.d("HomeScreen",haveSuppliers.toString())

    LazyColumn(
        modifier = Modifier
            .padding(innerPadding)
            .fillMaxSize()
            .background(
                color = Color.White
            )
            .padding(horizontal = 16.dp, vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {

        item {
            Greeting(
                navigatetoProfile = navigateToBankDetails,
                greeeting = greeting ?: "Good Morning, Bhaskar",
                formattedDate = formattedDate ?: "Monday, 06 June"
            )
        }
        item {
            RemainderCard(
                pendingInvoicesCount = pendingInvoicesCount,
                onClick = navigateToPendingInvoices
            )
        }

        item {

            Column(
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ){
                Row(
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    NavCard(
                        title = "Suppliers",
                        icon = painterResource(id = R.drawable.person),
                        modifier = Modifier.weight(1f),
                        onClick = navigateToSuppliers
                    )
                    NavCard(
                        title = "Invoices",
                        icon = painterResource(id = R.drawable.invoice),
                        modifier = Modifier.weight(1f),
                        onClick = {
                            if (haveSuppliers == true) {
                                viewModel.updateSelectedSupplier(null)
                                navigateToAddInvoice()
                            } else Toast.makeText(context, "No supplier available", Toast.LENGTH_SHORT).show()
                        }
                    )
                }

                Row(
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    NavCard(
                        title = "Payments",
                        icon = painterResource(id = R.drawable.bill),
                        modifier = Modifier.weight(1f),
                        onClick = {
                            if (haveSuppliers == true && haveBankAccounts == true) navigateToAddPayment()
                            else Toast.makeText(context, "Supplier or Bank Account not available", Toast.LENGTH_SHORT).show()
                        }
                    )
                    NavCard(
                        title = "Returns",
                        icon = painterResource(id = R.drawable.return_icon),
                        modifier = Modifier.weight(1f),
                        onClick = {  }
                    )
                }

            }
        }

        if(recentActivity.isEmpty()){
            item {
                EmptyContent(
                    description = "No Recent Activity Found",
                    type = "Recent Activity",
                    isButtonReq = false
                )
            }
        }
        else{
            item {
                Text(
                    text = "RECENT ACTIVITY",
                    style = MaterialTheme.typography.bodyLarge.copy(
                        fontWeight = FontWeight.Bold
                    )
                )
            }
            items(recentActivity){ item->
                when(item){
                    is RecentActivityItem.InvoiceItem -> {
                        InvoiceCard(
                            invoice = item.invoice,
                            onClick = {
                                viewModel.updateSelectedInvoice(item.invoice)
                                navigateToShowEditInvoice()
                            }
                        )
                    }
                    is RecentActivityItem.DebitNoteItem -> {
                        ReturnCard(
                            debitNote = item.debitNote,
                            onClick = {},
                        )
                    }
                    is RecentActivityItem.PaymentItem -> {
                        PaymentCard(
                            payment = item.payment,
                            onClick = {
                            }
                        )
                    }
                }

            }
        }

    }
}
