package com.example.sdmenswear.views

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.sdmenswear.Model.entity.Invoice
import com.example.sdmenswear.viewModel.MainViewModel
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.time.temporal.ChronoUnit

@Composable
fun PendingInvoicesScreen(
    innerPadding: PaddingValues,
    navigateBack: () -> Unit,
    navigateToShowEditInvoice: () -> Unit,
    viewModel: MainViewModel
) {
    val pendingInvoicesDueWithin10Days by viewModel.pendingInvoicesDueWithin10Days.observeAsState(emptyList())
    val pendingInvoicesCount by viewModel.pendingInvoicesCount.observeAsState(0)

    LaunchedEffect(Unit) {
        viewModel.loadPendingInvoicesDueWithin10Days()
    }

    Column(
        modifier = Modifier
            .padding(innerPadding)
            .fillMaxSize()
            .background(Color.White)
    ) {
        // Header
        PendingInvoicesHeader(
            onBackClick = navigateBack,
            invoiceCount = pendingInvoicesCount
        )

        // Content
        if (pendingInvoicesDueWithin10Days.isEmpty()) {
            EmptyPendingInvoicesContent()
        } else {
            PendingInvoicesList(
                invoices = pendingInvoicesDueWithin10Days,
                onInvoiceClick = { invoice ->
                    viewModel.updateSelectedInvoice(invoice)
                    navigateToShowEditInvoice()
                }
            )
        }
    }
}

@Composable
private fun PendingInvoicesHeader(
    onBackClick: () -> Unit,
    invoiceCount: Int
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.White)
            .padding(16.dp)
    ) {
        // Top bar with back button
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                shape = CircleShape,
                color = Color(0xFFe5eff4),
                modifier = Modifier
                    .size(40.dp)
                    .clickable { onBackClick() }
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Back",
                    modifier = Modifier.padding(8.dp),
                    tint = Color.Black
                )
            }

            Spacer(modifier = Modifier.width(16.dp))

            Text(
                text = "Payment Reminders",
                style = MaterialTheme.typography.headlineMedium.copy(
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                )
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Alert card
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color(0xFFFFF3E0) // Light orange background
            ),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    shape = CircleShape,
                    color = Color(0xFFFF9800), // Orange
                    modifier = Modifier.size(40.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Warning,
                        contentDescription = "Warning",
                        modifier = Modifier.padding(8.dp),
                        tint = Color.White
                    )
                }

                Spacer(modifier = Modifier.width(16.dp))

                Column {
                    Text(
                        text = "$invoiceCount Invoice${if (invoiceCount != 1) "s" else ""} Due Soon",
                        style = MaterialTheme.typography.bodyLarge.copy(
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF5D4037) // Dark brown
                        )
                    )
                    Text(
                        text = "Payment${if (invoiceCount != 1) "s" else ""} required within next 10 days",
                        style = MaterialTheme.typography.bodyMedium.copy(
                            color = Color(0xFF8D6E63) // Medium brown
                        )
                    )
                }
            }
        }
    }
}

@Composable
private fun EmptyPendingInvoicesContent() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(32.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Surface(
            shape = CircleShape,
            color = Color(0xFFE8F5E8), // Light green
            modifier = Modifier.size(80.dp)
        ) {
            Icon(
                imageVector = Icons.Default.Warning,
                contentDescription = "No pending invoices",
                modifier = Modifier.padding(20.dp),
                tint = Color(0xFF4CAF50) // Green
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "All Clear!",
            style = MaterialTheme.typography.headlineMedium.copy(
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "No invoices are due within the next 10 days.\nYour payments are up to date.",
            style = MaterialTheme.typography.bodyLarge.copy(
                color = Color.Gray,
                textAlign = TextAlign.Center,
                lineHeight = 24.sp
            )
        )
    }
}

@Composable
private fun PendingInvoicesList(
    invoices: List<Invoice>,
    onInvoiceClick: (Invoice) -> Unit
) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        contentPadding = PaddingValues(vertical = 8.dp)
    ) {
        item {
            Text(
                text = "INVOICES DUE SOON",
                style = MaterialTheme.typography.bodyLarge.copy(
                    fontWeight = FontWeight.Bold,
                    color = Color.Gray
                ),
                modifier = Modifier.padding(vertical = 8.dp)
            )
        }

        items(invoices) { invoice ->
            PendingInvoiceCard(
                invoice = invoice,
                onClick = { onInvoiceClick(invoice) }
            )
        }
    }
}

@Composable
private fun PendingInvoiceCard(
    invoice: Invoice,
    onClick: () -> Unit
) {
    val formatter = DateTimeFormatter.ofPattern("dd/M/yyyy")

    // Calculate days remaining
    val daysRemaining = try {
        val invoiceDate = LocalDate.parse(invoice.InvoiceDate, formatter)
        val dueDate = invoiceDate.plusDays(invoice.PaymentReminderDays.toLong())
        val today = LocalDate.now()
        ChronoUnit.DAYS.between(today, dueDate).toInt()
    } catch (e: Exception) {
        0
    }

    val urgencyColor = when {
        daysRemaining <= 2 -> Color(0xFFFF5252) // Red - Very urgent
        daysRemaining <= 5 -> Color(0xFFFF9800) // Orange - Urgent
        else -> Color(0xFFFFC107) // Amber - Soon
    }

    val urgencyText = when {
        daysRemaining <= 0 -> "OVERDUE"
        daysRemaining == 1 -> "DUE TOMORROW"
        daysRemaining <= 2 -> "DUE IN $daysRemaining DAYS"
        else -> "DUE IN $daysRemaining DAYS"
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            // Header row with invoice number and urgency
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = invoice.InvoiceNumber,
                    style = MaterialTheme.typography.bodyLarge.copy(
                        fontWeight = FontWeight.Bold,
                        color = Color.Black
                    )
                )

                Surface(
                    shape = RoundedCornerShape(20.dp),
                    color = urgencyColor.copy(alpha = 0.1f)
                ) {
                    Text(
                        text = urgencyText,
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontWeight = FontWeight.Bold,
                            color = urgencyColor
                        ),
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Supplier and dates
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Supplier",
                        style = MaterialTheme.typography.bodySmall.copy(
                            color = Color.Gray,
                            fontWeight = FontWeight.Medium
                        )
                    )
                    Text(
                        text = invoice.SupplierName,
                        style = MaterialTheme.typography.bodyMedium.copy(
                            fontWeight = FontWeight.Medium,
                            color = Color.Black
                        )
                    )
                }

                Column(horizontalAlignment = Alignment.End) {
                    Text(
                        text = "Invoice Date",
                        style = MaterialTheme.typography.bodySmall.copy(
                            color = Color.Gray,
                            fontWeight = FontWeight.Medium
                        )
                    )
                    Text(
                        text = invoice.InvoiceDate,
                        style = MaterialTheme.typography.bodyMedium.copy(
                            fontWeight = FontWeight.Medium,
                            color = Color.Black
                        )
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Amount and payment terms
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Bottom
            ) {
                Column {
                    Text(
                        text = "Amount",
                        style = MaterialTheme.typography.bodySmall.copy(
                            color = Color.Gray,
                            fontWeight = FontWeight.Medium
                        )
                    )
                    Text(
                        text = "₹${formatIndianAmount(invoice.Amount.toString())}",
                        style = MaterialTheme.typography.headlineSmall.copy(
                            fontWeight = FontWeight.Bold,
                            color = Color.Black
                        )
                    )
                }

                Column(horizontalAlignment = Alignment.End) {
                    Text(
                        text = "Payment Terms",
                        style = MaterialTheme.typography.bodySmall.copy(
                            color = Color.Gray,
                            fontWeight = FontWeight.Medium
                        )
                    )
                    Text(
                        text = "${invoice.PaymentReminderDays} days",
                        style = MaterialTheme.typography.bodyMedium.copy(
                            fontWeight = FontWeight.Medium,
                            color = Color.Black
                        )
                    )
                }
            }
        }
    }
}
