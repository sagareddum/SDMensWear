package com.example.sdmenswear.views

import android.app.DatePickerDialog
import android.util.Log
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.TextRange
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.sdmenswear.Model.entity.DebitNote
import com.example.sdmenswear.Model.entity.Invoice
import com.example.sdmenswear.Model.entity.Payment
import java.util.Calendar
import kotlin.math.roundToInt


@Composable
fun NavCard(
    modifier: Modifier = Modifier,
    title: String = "Suppliers",
    icon: Painter,
    onClick: (() -> Unit)? = null
) {
    Card(
        modifier = modifier
            .clickable { onClick?.invoke() },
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
                painter = icon,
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
fun RemainderCard(pendingInvoicesCount: Int = 0, onClick: () -> Unit = {}){
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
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
                    text = pendingInvoicesCount.toString(),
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
                text = "Due Within 10 Days",
                style = MaterialTheme.typography.bodyMedium.copy(
                    fontWeight = FontWeight.Medium,
                    color = Color(0xFF4e5f6c)
                )
            )
        }
    }
}

fun formattedAmountToDouble(formatted: String): Int {
    return formatted.replace(",", "").toIntOrNull() ?: 0
}

fun formatIndianAmount(input: String): String {
    val digits = input.filter { it.isDigit() }
    if (digits.isEmpty()) return ""
    val lastThree = digits.takeLast(3)
    val remaining = digits.dropLast(3)
    val grouped = remaining.reversed().chunked(2).joinToString(",").reversed()
    return if (grouped.isNotEmpty()) "$grouped,$lastThree" else lastThree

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
    isBankAccount: Boolean = false,
    isAmount: Boolean = false,
    isPhoneNumber: Boolean = false
) {
    fun formatBankAccount(input: String): String {
        val digits = input.filter { it.isDigit() }.take(16)
        return digits.chunked(4).joinToString(" ")
    }

    fun rawBankAccountInput(input: String): String {
        return input.filter { it.isDigit() }.take(16)
    }

    fun rawAmountInput(input: String): String {
        return input.filter { it.isDigit() }
    }

    fun rawPhoneNumberInput(input: String): String {
        return input.filter { it.isDigit() }.take(10)
    }

    // For text fields, use the value as-is without formatting
    val displayValue = if (!isBankAccount && !isAmount && !isNumarical && !isPhoneNumber) {
        value
    } else {
        val rawText = value.text
        val formattedText = when {
            isBankAccount -> formatBankAccount(rawText)
            isAmount -> formatIndianAmount(rawText)
            else -> rawText
        }

        val rawBeforeCursor = value.text.take(value.selection.end)
        val formattedBeforeCursor = when {
            isBankAccount -> formatBankAccount(rawBeforeCursor)
            isAmount -> formatIndianAmount(rawBeforeCursor)
            else -> rawBeforeCursor
        }
        val selectionOffset = TextRange(formattedBeforeCursor.length)

        TextFieldValue(formattedText, selection = selectionOffset)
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
            value = displayValue,
            onValueChange = { newValue ->
                // For text input, pass the value unchanged to preserve IME composition
                if (!isBankAccount && !isAmount && !isNumarical && !isPhoneNumber) {
                    onValueChange(newValue)
                } else {
                    // For numeric fields, apply transformation
                    val raw = when {
                        isBankAccount -> rawBankAccountInput(newValue.text)
                        isAmount -> rawAmountInput(newValue.text)
                        isPhoneNumber -> rawPhoneNumberInput(newValue.text)
                        else -> newValue.text
                    }
                    onValueChange(TextFieldValue(raw, selection = TextRange(raw.length)))
                }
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
                if (displayValue.text.isEmpty()) {
                    Text(
                        text = placeholder,
                        style = MaterialTheme.typography.bodyLarge.copy(color = Color.Gray)
                    )
                }
                innerTextField()
            },
            keyboardOptions = if (isBankAccount || isNumarical || isAmount) {
                KeyboardOptions.Default.copy(keyboardType = KeyboardType.Number)
            } else if (isPhoneNumber) {
                KeyboardOptions.Default.copy(keyboardType = KeyboardType.Phone)
            } else {
                KeyboardOptions.Default.copy(
                    keyboardType = KeyboardType.Text,
                    autoCorrectEnabled = true,
                    capitalization = KeyboardCapitalization.Sentences,
                    imeAction = ImeAction.Default
                )
            },
            keyboardActions = KeyboardActions.Default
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
    val monthNumber = parts[1].toIntOrNull()

    val months = listOf(
        "JAN", "FEB", "MAR", "APR", "MAY", "JUN",
        "JUL", "AUG", "SEP", "OCT", "NOV", "DEC"
    )

    val month = if (monthNumber != null && monthNumber in 1..12) {
        months[monthNumber - 1]
    } else {
        "UNKNOWN"
    }

    return Pair(day, month)
}



@Composable
fun ReturnCard(
    debitNote: DebitNote,
    onClick: () -> Unit,
) {
    Log.d("ParseLogs", debitNote.toString())
    val (day, month) = parseDate(debitNote.DebitNoteDate)

    Column(
        modifier = Modifier
            .padding(horizontal = 8.dp, vertical = 8.dp)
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

            Spacer(modifier = Modifier.width(32.dp))

            // Return Details
            Column {
                Text(
                    text = "Re No: ${debitNote.ReturnNumber}",
                    style = MaterialTheme.typography.bodyLarge.copy(
                        fontWeight = FontWeight.Bold
                    )
                )
                Text(
                    text = "To ${debitNote.SupplierName} Via ${debitNote.TransportName}",
                    style = MaterialTheme.typography.bodySmall.copy(
                        fontWeight = FontWeight.Medium,
                        color = Color.Gray
                    )
                )
            }
            Spacer(modifier = Modifier.weight(1f))
            Column(horizontalAlignment = Alignment.End) {
                Text(
                    text = "₹${formatIndianAmount(debitNote.Amount.toString())}",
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
            .padding(horizontal = 8.dp, vertical = 8.dp)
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

            Spacer(modifier = Modifier.width(32.dp))

            // Payment Details
            Column {
                Text(
                    text = "Mode: ${payment.PaymentMode}",
                    style = MaterialTheme.typography.bodyLarge.copy(
                        fontWeight = FontWeight.Bold
                    )
                )

                if(payment.CheckNo != null) {
                    Text(
                        text = "Check No: ${payment.CheckNo} to ${payment.SupplierName}",
                        style = MaterialTheme.typography.bodySmall.copy(
                            fontWeight = FontWeight.Medium,
                            color = Color.Gray
                        )
                    )
                }
                else{
                    Text(
                        text = "To ${payment.SupplierName}",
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
                    text = "₹${formatIndianAmount(payment.Amount.toString())}",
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
fun PaymentCard1(
    payment: Payment,
    onClick: () -> Unit
) {
    val (day, month) = parseDate(payment.PaymentDate)

    Column(
        modifier = Modifier
            .padding(horizontal = 8.dp, vertical = 8.dp)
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

            Spacer(modifier = Modifier.width(32.dp))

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

                Text(
                    text = "Bank : ${payment.BankName}",
                    style = MaterialTheme.typography.bodySmall.copy(
                        fontWeight = FontWeight.Medium,
                        color = Color.Gray
                    )
                )
            }

            Spacer(modifier = Modifier.weight(1f))

            // Amount
            Column(horizontalAlignment = Alignment.End) {
                Text(
                    text = "₹${formatIndianAmount(payment.Amount.toString())}",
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

val statusColors = mapOf(
    "complete" to Color(0xFF4CAF50),
    "pending" to Color(0xFFFF9800),
    "partially complete" to Color(0xFF03A9F4)
)




@Composable
fun InvoiceCard(
    invoice : Invoice,
    onClick: () -> Unit
) {

    val statusColor = statusColors[invoice.PaymentStatus.lowercase()] ?: Color.Gray

    Log.d("ParseLogs",invoice.toString())

    val(day, month) = parseDate(invoice.InvoiceDate)

    Column(
        modifier = Modifier
            .padding(horizontal = 8.dp, vertical = 8.dp)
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

            Spacer(modifier = Modifier.width(32.dp))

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
                    text = "To ${invoice.SupplierName}",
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
                    text = "₹${formatIndianAmount(invoice.Amount.toString())}",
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


@Composable
fun EmptyContent(
    onAddClick: (( ) -> Unit)? = null,
    description : String,
    type : String = "",
    isButtonReq : Boolean = true,
    icon: Painter? = null
) {

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(32.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        if (icon != null) {
            Icon(
                icon,
                contentDescription = "Add Supplier",
                tint = Color.Gray,
                modifier = Modifier.size(72.dp)
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = description,
            style = MaterialTheme.typography.headlineSmall.copy(
                color = Color.Gray,
                fontWeight = FontWeight.Medium
            )
        )

        Spacer(modifier = Modifier.height(16.dp))

        if(isButtonReq){
            Button(
                onClick = {
                    onAddClick?.invoke()
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Black,
                    contentColor = Color.White
                ),
                shape = RoundedCornerShape(50),
                contentPadding = PaddingValues(horizontal = 24.dp, vertical = 12.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "Add",
                    modifier = Modifier.size(20.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text("Add ${type}")
            }
        }
    }
}

@Composable
fun SwipeToDeleteContainer(
    modifier: Modifier = Modifier,
    onDelete: () -> Unit,
    content: @Composable RowScope.() -> Unit
) {
    var offsetX by remember { mutableFloatStateOf(0f) }
    val animatedOffsetX by animateFloatAsState(
        targetValue = offsetX,
        animationSpec = tween(durationMillis = 300),
        label = "offset_animation"
    )

    val deleteButtonWidth = 60.dp
    val maxSwipeDistancePx = with(LocalDensity.current) { -deleteButtonWidth.toPx() }

    Box(
        modifier = modifier.fillMaxWidth()
    ) {

        // Background delete area
        if (animatedOffsetX < 0) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .matchParentSize()
                    .background(Color.Red),
                horizontalArrangement = Arrangement.End,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .width(deleteButtonWidth)
                        .fillMaxHeight()
                        .clickable { onDelete() },
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Delete,
                        contentDescription = "Delete",
                        tint = Color.White,
                        modifier = Modifier.size(28.dp)
                    )
                }
            }
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .offset { IntOffset(animatedOffsetX.roundToInt(), 0) }
                .pointerInput(Unit) {
                    detectHorizontalDragGestures(
                        onDragEnd = {
                            offsetX = if (offsetX < maxSwipeDistancePx / 2) {
                                maxSwipeDistancePx
                            } else {
                                0f
                            }
                        }
                    ) { _, dragAmount ->
                        offsetX = (offsetX + dragAmount).coerceIn(maxSwipeDistancePx, 0f)
                    }
                }
                .background(Color.White),
            content = content
        )
    }
}
