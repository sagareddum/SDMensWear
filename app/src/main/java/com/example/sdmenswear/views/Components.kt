package com.example.sdmenswear.views

import android.app.DatePickerDialog
import android.content.Context
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldColors
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextRange
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.sdmenswear.Model.entity.DebitNote
import com.example.sdmenswear.Model.entity.Invoice
import com.example.sdmenswear.Model.entity.Payment
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale
@Composable
fun RecentActivity(
    onClick: () -> Unit = {}
) {

    Column(
        modifier = Modifier
            .padding(16.dp)
            .fillMaxWidth()
            .clickable(
                onClick = onClick
            ),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Column {
                Text(
                    text = "INV",
                    style = MaterialTheme.typography.bodyLarge.copy(
                        fontWeight = FontWeight.Bold
                    )
                )
                Text(
                    text = "25",
                    style = MaterialTheme.typography.bodyMedium.copy(
                        fontWeight = FontWeight.Medium,
                        color = Color.Gray
                    )
                )
                Text(
                    text = "FEBRUARY",
                    style = MaterialTheme.typography.bodySmall.copy(
                        fontWeight = FontWeight.Medium,
                        color = Color.Gray
                    )
                )
            }
            Spacer(modifier = Modifier.weight(1f))
            Column {
                Text(
                    text = "Sagar Textiles",
                    style = MaterialTheme.typography.bodyLarge.copy(
                        fontWeight = FontWeight.Bold
                    )
                )
                Text(
                    text = "Payment",
                    style = MaterialTheme.typography.bodySmall.copy(
                        fontWeight = FontWeight.Medium,
                        color = Color.Gray
                    )
                )
            }
            Spacer(modifier = Modifier.weight(1f))
            Column {
                Text(
                    text = "₹15000",
                    style = MaterialTheme.typography.bodyLarge.copy(
                        fontWeight = FontWeight.Bold
                    )
                )
            }
        }
        Spacer(modifier = Modifier.height(8.dp))
        HorizontalDivider()
    }
}



@Composable
fun NavCard(
    modifier: Modifier = Modifier,
    title: String = "Suppliers",
    icon: ImageVector = Icons.Outlined.Person,
    onClick: () -> Unit
) {
    Card(
        modifier = modifier
            .clickable { onClick() },
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.dp, Color.LightGray),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Profile Icon
            Icon(
                imageVector = icon,
                contentDescription = title,
                modifier = Modifier
                    .size(48.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = title,
                style = MaterialTheme.typography.bodyLarge.copy(
                    fontWeight = FontWeight.Medium
                ),
                color = MaterialTheme.colorScheme.onSurface
            )

        }
    }
}

@Composable
fun RemainderCard(){
    Card(
        modifier = Modifier
            .padding(16.dp)
            .fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFFe5eff4)
        )


    ){
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = "PAYMENT REMAINDERS",
                style = MaterialTheme.typography.bodyMedium.copy(
                    fontWeight = FontWeight.Medium,
                    color = Color(0xFF4e5f6c)
                ),

            )
            Row(
                verticalAlignment = Alignment.Bottom
            ) {
                Text(
                    text = "10",
                    style = MaterialTheme.typography.bodyLarge.copy(
                        fontWeight = FontWeight.Medium,
                        letterSpacing = (-4).sp
                    ),
                    fontSize = 48.sp,
                )
                Spacer(modifier = Modifier.width(4.dp)) // Smaller space
                Text(
                    text = "DEADLINES",
                    style = MaterialTheme.typography.bodyMedium.copy(
                        fontWeight = FontWeight.Medium
                    ),
                    modifier = Modifier.padding(bottom = 8.dp)
                )
            }

            Text(
                text = "Due Soon",
                style = MaterialTheme.typography.bodyMedium.copy(
                    fontWeight = FontWeight.Medium,
                    color = Color(0xFF4e5f6c)
                )
            )
        }
    }
}


@Composable
fun AppTextbox(
    heading: String,
    placeholder: String,
    enabled: Boolean,
    value: TextFieldValue,
    modifier: Modifier = Modifier,
    onValueChange: (TextFieldValue) -> Unit = {},
    isNumarical: Boolean = false,
    isBankAccount: Boolean = false
) {
    fun formatBankAccount(input: String): String {
        val digits = input.filter { it.isDigit() }.take(16)
        return digits.chunked(4).joinToString(" ")
    }

    fun rawBankAccountInput(input: String): String {
        return input.filter { it.isDigit() }.take(16)
    }

    val rawText = value.text
    val formattedText = if (isBankAccount) formatBankAccount(rawText) else rawText

    // Estimate cursor position after formatting
    val selectionOffset = remember(value) {
        val rawBeforeCursor = value.text.take(value.selection.end)
        val formattedBeforeCursor = if (isBankAccount) formatBankAccount(rawBeforeCursor) else rawBeforeCursor
        TextRange(formattedBeforeCursor.length)
    }

    Column(
        modifier = modifier.padding(horizontal = 16.dp)
    ) {
        Text(
            text = heading,
            style = MaterialTheme.typography.bodyLarge.copy(
                fontWeight = FontWeight.Normal
            )
        )
        Spacer(modifier = Modifier.height(4.dp))
        BasicTextField(
            value = TextFieldValue(formattedText, selection = selectionOffset),
            onValueChange = {
                val raw = if (isBankAccount) rawBankAccountInput(it.text) else it.text
                val newSelection = it.selection
                onValueChange(TextFieldValue(raw, newSelection))
            },
            singleLine = true,
            enabled = enabled,
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp)
                .background(Color(0xFFF0F0F0), shape = RoundedCornerShape(12.dp))
                .padding(horizontal = 16.dp, vertical = 16.dp),
            textStyle = MaterialTheme.typography.bodyLarge.copy(
                fontWeight = FontWeight.Medium,
                color = Color.Black
            ),
            decorationBox = { innerTextField ->
                if (formattedText.isEmpty()) {
                    Text(
                        text = placeholder,
                        style = MaterialTheme.typography.bodyLarge.copy(color = Color.Gray)
                    )
                }
                innerTextField()
            },
            keyboardOptions = if (isBankAccount || isNumarical)
                KeyboardOptions.Default.copy(keyboardType = KeyboardType.Number)
            else
                KeyboardOptions.Default.copy(keyboardType = KeyboardType.Text)
        )
    }
}




@Composable
fun AppDatePicker(
    modifier: Modifier = Modifier,
    label: String = "Select Date",
    selectedDate: String,
    onDateSelected: (String) -> Unit
) {
    val context = LocalContext.current
    val calendar = Calendar.getInstance()

    val datePickerDialog = DatePickerDialog(
        context,
        { _, year, month, dayOfMonth ->
            val date = "${dayOfMonth}/${month + 1}/${year}"
            onDateSelected(date)
        },
        calendar.get(Calendar.YEAR),
        calendar.get(Calendar.MONTH),
        calendar.get(Calendar.DAY_OF_MONTH)
    )

    Column(
        modifier = modifier.padding(horizontal = 16.dp)
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodyLarge.copy(
                fontWeight = FontWeight.Normal
            )
        )
        Spacer(modifier = Modifier.height(4.dp))
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp)
                .background(Color(0xFFF0F0F0), shape = RoundedCornerShape(12.dp))
                .clickable { datePickerDialog.show() }
                .padding(horizontal = 16.dp, vertical = 16.dp),
            contentAlignment = Alignment.CenterStart
        ) {
            Text(
                text = if (selectedDate.isNotEmpty()) selectedDate else "Select Date",
                style = MaterialTheme.typography.bodyLarge.copy(
                    fontWeight = FontWeight.Medium,
                    color = if (selectedDate.isNotEmpty()) Color.Black else Color.Gray
                )
            )
        }
    }
}





fun parseDate(dateString: String): Pair<String, String> {
    val parts = dateString.split("/")
    val day = parts[0]
    val monthNumber = parts[1].toInt()

    val months = listOf(
        "JANUARY", "FEBRUARY", "MARCH", "APRIL", "MAY", "JUNE",
        "JULY", "AUGUST", "SEPTEMBER", "OCTOBER", "NOVEMBER", "DECEMBER"
    )

    val month = months[monthNumber - 1]
    return Pair(day, month)
}

@Composable
fun ReturnCard(
    debitNote: DebitNote,
    onClick: () -> Unit
) {
    val (day, month) = parseDate(debitNote.DebitNoteDate)

    Column(
        modifier = Modifier
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .fillMaxWidth()
            .clickable(onClick = onClick)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            // Date
            Column {
                Text(
                    text = day,
                    style = MaterialTheme.typography.bodyMedium.copy(
                        fontWeight = FontWeight.Medium,
                        color = Color.Gray
                    )
                )
                Text(
                    text = month,
                    style = MaterialTheme.typography.bodySmall.copy(
                        fontWeight = FontWeight.Medium,
                        color = Color.Gray
                    )
                )
            }

            Spacer(modifier = Modifier.weight(1f))

            // Return Details
            Column {
                Text(
                    text = "Return No: ${debitNote.ReturnNumber}",
                    style = MaterialTheme.typography.bodyLarge.copy(
                        fontWeight = FontWeight.Bold
                    )
                )
                Text(
                    text = "Transport: ${debitNote.TransportName}",
                    style = MaterialTheme.typography.bodySmall.copy(
                        fontWeight = FontWeight.Medium,
                        color = Color.Gray
                    )
                )
            }
            Spacer(modifier = Modifier.weight(1f))
            Column(horizontalAlignment = Alignment.End) {
                Text(
                    text = "₹%.2f".format(debitNote.Amount),
                    style = MaterialTheme.typography.bodyLarge.copy(
                        fontWeight = FontWeight.Bold
                    )
                )
            }
        }
        Spacer(modifier = Modifier.height(8.dp))
        HorizontalDivider()
    }
}

@Composable
fun PaymentCard(
    payment: Payment,
    onClick: () -> Unit
) {
    val (day, month) = parseDate(payment.PaymentDate)

    Column(
        modifier = Modifier
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .fillMaxWidth()
            .clickable(onClick = onClick)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            // Date
            Column {
                Text(
                    text = day,
                    style = MaterialTheme.typography.bodyMedium.copy(
                        fontWeight = FontWeight.Medium,
                        color = Color.Gray
                    )
                )
                Text(
                    text = month,
                    style = MaterialTheme.typography.bodySmall.copy(
                        fontWeight = FontWeight.Medium,
                        color = Color.Gray
                    )
                )
            }

            Spacer(modifier = Modifier.weight(1f))

            // Payment Details
            Column {
                Text(
                    text = "Mode: ${payment.PaymentMode}",
                    style = MaterialTheme.typography.bodyLarge.copy(
                        fontWeight = FontWeight.Bold
                    )
                )

                payment.CheckNo?.let {
                    Text(
                        text = "Check No: $it",
                        style = MaterialTheme.typography.bodySmall.copy(
                            fontWeight = FontWeight.Medium,
                            color = Color.Gray
                        )
                    )
                }

                payment.BankAccountID?.let {
                    Text(
                        text = "Bank ID: $it",
                        style = MaterialTheme.typography.bodySmall.copy(
                            fontWeight = FontWeight.Medium,
                            color = Color.Gray
                        )
                    )
                }
            }

            Spacer(modifier = Modifier.weight(1f))

            // Amount
            Column(horizontalAlignment = Alignment.End) {
                Text(
                    text = "₹%.2f".format(payment.Amount),
                    style = MaterialTheme.typography.bodyLarge.copy(
                        fontWeight = FontWeight.Bold
                    )
                )
            }
        }

        Spacer(modifier = Modifier.height(8.dp))
        HorizontalDivider()
    }
}

@Composable
fun InvoiceCard(
    invoice : Invoice,
    onClick: () -> Unit
) {
    val statusColor = when (invoice.PaymentStatus.lowercase()) {
        "paid" -> Color(0xFF4CAF50)
        "pending" -> Color(0xFFFF9800)
        "partially paid" -> Color(0xFF03A9F4)
        else -> Color.Gray
    }

    val(day, month) = parseDate(invoice.InvoiceDate)

    Column(
        modifier = Modifier
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .fillMaxWidth()
            .clickable(
                onClick = onClick
            )
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            // Date Column
            Column {
                Text(
                    text = day,
                    style = MaterialTheme.typography.bodyMedium.copy(
                        fontWeight = FontWeight.Medium,
                        color = Color.Gray
                    )
                )
                Text(
                    text = month,
                    style = MaterialTheme.typography.bodySmall.copy(
                        fontWeight = FontWeight.Medium,
                        color = Color.Gray
                    )
                )
            }

            Spacer(modifier = Modifier.weight(1f))

            // Invoice Info Column
            Column(

            ) {
                Text(
                    text = invoice.InvoiceNumber,
                    style = MaterialTheme.typography.bodyLarge.copy(
                        fontWeight = FontWeight.Bold
                    )
                )
                Text(
                    text = "Reminder in ${invoice.PaymentReminderDays} days",
                    style = MaterialTheme.typography.bodySmall.copy(
                        fontWeight = FontWeight.Medium,
                        color = Color.Gray
                    )
                )
            }

            Spacer(modifier = Modifier.weight(1f))

            // Amount and Status Column
            Column(horizontalAlignment = Alignment.End) {
                Text(
                    text = "₹%.2f".format(invoice.Amount),
                    style = MaterialTheme.typography.bodyLarge.copy(
                        fontWeight = FontWeight.Bold
                    )
                )
                Text(
                    text = invoice.PaymentStatus,
                    color = statusColor,
                    style = MaterialTheme.typography.bodySmall.copy(
                        fontWeight = FontWeight.Medium
                    )
                )
            }
        }

        Spacer(modifier = Modifier.height(8.dp))
        HorizontalDivider()
    }
}





