package com.example.sdmenswear.views

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.sdmenswear.Model.entity.BankAccount
import com.example.sdmenswear.viewModel.MainViewModel

@Composable
fun BankCard(
    onclick : () -> Unit,
    bankdetails : BankAccount
){
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 16.dp),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        )
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Text(
                    text = bankdetails.BankName,
                    style = MaterialTheme.typography.bodyLarge.copy(
                        fontWeight = FontWeight.Bold,
                        fontSize = 24.sp
                    )
                )
                Text(
                    text = bankdetails.AccountNumber,
                    style = MaterialTheme.typography.bodyMedium.copy(
                        fontWeight = FontWeight.Normal,
                        fontSize = 20.sp
                    )
                )

                Text(
                    text = bankdetails.ExpiryDate,
                    style = MaterialTheme.typography.bodyMedium.copy(
                        fontWeight = FontWeight.Normal,
                        fontSize = 20.sp
                    )
                )
            }
            Spacer(modifier = Modifier.weight(1f))
            Box(
                modifier = Modifier
                    .background(
                        shape = RoundedCornerShape(8.dp),
                        color = Color(0xFFC2C2C2)
                    )
                    .clickable(
                        onClick = onclick
                    )
            ) {
                Icon(
                    imageVector = Icons.Default.Edit,
                    contentDescription = "Edit",
                    modifier = Modifier
                        .padding(8.dp)
                )
            }

        }
    }
}


@Composable
fun MyBankAccountsScreen(
    viewModel: MainViewModel,
    navigateToHomeScreen : ()->Unit
) {
    var showDialog by remember { mutableStateOf(false) }
    var selectedBankAccount by remember { mutableStateOf<BankAccount?>(null) }

    val bankAccounts by viewModel.bankAccounts.observeAsState(emptyList())


    Scaffold(
        topBar = {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                contentDescription = "Profile",
                modifier = Modifier
                    .padding(WindowInsets.statusBars.asPaddingValues())
                    .padding(16.dp)
                    .clickable {
                        selectedBankAccount = null
                        navigateToHomeScreen()
                    }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier.padding(innerPadding)
                .padding(16.dp)
        ) {
            Text(
                text = "My Bank",
                style = MaterialTheme.typography.headlineLarge.copy(
                    fontWeight = FontWeight.Medium,
                    fontSize = 48.sp
                )
            )
            Text(
                text = "Accounts",
                style = MaterialTheme.typography.headlineLarge.copy(
                    fontWeight = FontWeight.Medium,
                    fontSize = 48.sp
                )
            )
            Spacer(modifier = Modifier.height(16.dp))

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        shape = RoundedCornerShape(12.dp),
                        color = Color(0xFFC2C2C2)
                    )
                    .clickable {
                        selectedBankAccount = null
                        showDialog = true
                    }
                    .padding(16.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "+ Add Bank Account",
                    style = MaterialTheme.typography.bodyLarge.copy(
                        fontWeight = FontWeight.Normal,
                        fontSize = 24.sp
                    )
                )
            }

            LazyColumn{
                item{
                    Spacer(modifier = Modifier.height(16.dp))
                }
                items(bankAccounts){
                    bankdetails ->
                    BankCard(
                        bankdetails = bankdetails,
                        onclick = {
                            selectedBankAccount = bankdetails
                            showDialog = true
                        }
                    )
                }
            }


            Spacer(modifier = Modifier.height(16.dp))

        }

        if (showDialog) {
            AddBankAccountDialog(
                onDismiss = { showDialog = false },
                onDone = { bankName, accountNumber, expiryDate, accountHolderName ->
                    if(selectedBankAccount == null){
                        viewModel.insertBankAccount(
                            BankAccount(
                                BankName = bankName,
                                AccountNumber = accountNumber,
                                ExpiryDate = expiryDate,
                                AccountHolderName = accountHolderName
                            ))
                    }
                    else{
                        viewModel.updateBankAccount(
                            BankAccount(
                                BankAccountID = selectedBankAccount!!.BankAccountID,
                                BankName = bankName,
                                AccountNumber = accountNumber,
                                ExpiryDate = expiryDate,
                                AccountHolderName = accountHolderName
                        ))
                    }
                    showDialog = false
                },
                bankDetails = selectedBankAccount
            )
        }
    }
}



@Composable
fun AddBankAccountDialog(
    onDismiss: () -> Unit,
    onDone: (String, String, String, String) -> Unit,
    bankDetails: BankAccount? = null
) {
    var bankName by remember { mutableStateOf(TextFieldValue(bankDetails?.BankName ?: "")) }
    var accountNumber by remember { mutableStateOf(TextFieldValue(bankDetails?.AccountNumber ?: "")) }
    var expiryDate by remember { mutableStateOf(TextFieldValue(bankDetails?.ExpiryDate ?: "")) }
    var accountHolderName by remember { mutableStateOf(TextFieldValue(bankDetails?.AccountHolderName ?: "")) }


    Dialog(onDismissRequest = { onDismiss() }) {
        Surface(
            shape = RoundedCornerShape(16.dp),
            color = Color.White
        ) {
            Column(
                modifier = Modifier
                    .padding(16.dp)
                    .fillMaxWidth()
            ) {
                Text(
                    text = if(bankDetails != null)"Edit Bank Account" else "Add Bank Account",
                    style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold),
                    modifier = Modifier.padding(bottom = 16.dp)
                )

                AppTextbox(
                    heading = "Bank Name",
                    placeholder = "Enter Bank Name",
                    enabled = true,
                    value = bankName,
                    onValueChange = { bankName = it }
                )

                AppTextbox(
                    heading = "Account Number",
                    placeholder = "Enter Account Number",
                    enabled = true,
                    value = accountNumber,
                    onValueChange = { accountNumber = it },
                    isBankAccount = true
                )

                AppTextbox(
                    heading = "Expiry Date",
                    placeholder = "Enter Expiry Date",
                    enabled = true,
                    value = expiryDate,
                    onValueChange = { expiryDate = it }
                )

                AppTextbox(
                    heading = "Account Holder Name",
                    placeholder = "Enter Account Holder Name",
                    enabled = true,
                    value = accountHolderName,
                    onValueChange = { accountHolderName = it }
                )

                Spacer(modifier = Modifier.height(16.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    Button(
                        onClick = { onDismiss() },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color.Black,
                            contentColor = Color.White
                        ),
                        shape = RoundedCornerShape(12.dp),
                        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 8.dp),
                        modifier = Modifier.height(40.dp)
                    ) {
                        Text(
                            text = "Cancel"
                        )
                    }
                    Button(
                        onClick = { onDone(bankName.text, accountNumber.text, expiryDate.text, accountHolderName.text) },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color.Black,
                            contentColor = Color.White
                        ),
                        shape = RoundedCornerShape(12.dp),
                        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 8.dp),
                        modifier = Modifier.height(40.dp)
                    ) {
                        Text(
                            text = "Done"
                        )
                    }
                }
            }
        }
    }
}
