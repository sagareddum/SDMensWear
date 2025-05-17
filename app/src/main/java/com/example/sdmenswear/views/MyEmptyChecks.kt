package com.example.sdmenswear.views

//import androidx.compose.foundation.background
//import androidx.compose.foundation.clickable
//import androidx.compose.foundation.layout.Arrangement
//import androidx.compose.foundation.layout.Box
//import androidx.compose.foundation.layout.Column
//import androidx.compose.foundation.layout.PaddingValues
//import androidx.compose.foundation.layout.Row
//import androidx.compose.foundation.layout.Spacer
//import androidx.compose.foundation.layout.WindowInsets
//import androidx.compose.foundation.layout.asPaddingValues
//import androidx.compose.foundation.layout.fillMaxWidth
//import androidx.compose.foundation.layout.height
//import androidx.compose.foundation.layout.padding
//import androidx.compose.foundation.layout.statusBars
//import androidx.compose.foundation.lazy.LazyColumn
//import androidx.compose.foundation.lazy.items
//import androidx.compose.foundation.shape.RoundedCornerShape
//import androidx.compose.material.icons.Icons
//import androidx.compose.material.icons.automirrored.filled.ArrowBack
//import androidx.compose.material.icons.filled.Edit
//import androidx.compose.material3.Button
//import androidx.compose.material3.ButtonDefaults
//import androidx.compose.material3.Card
//import androidx.compose.material3.CardDefaults
//import androidx.compose.material3.Icon
//import androidx.compose.material3.MaterialTheme
//import androidx.compose.material3.Scaffold
//import androidx.compose.material3.Surface
//import androidx.compose.material3.Text
//import androidx.compose.runtime.Composable
//import androidx.compose.runtime.getValue
//import androidx.compose.runtime.livedata.observeAsState
//import androidx.compose.runtime.mutableStateOf
//import androidx.compose.runtime.remember
//import androidx.compose.runtime.setValue
//import androidx.compose.ui.Alignment
//import androidx.compose.ui.Modifier
//import androidx.compose.ui.graphics.Color
//import androidx.compose.ui.text.font.FontWeight
//import androidx.compose.ui.text.input.TextFieldValue
//import androidx.compose.ui.tooling.preview.Preview
//import androidx.compose.ui.unit.dp
//import androidx.compose.ui.unit.sp
//import androidx.compose.ui.window.Dialog
//import com.example.sdmenswear.Model.entity.EmptyCheck
//import com.example.sdmenswear.viewModel.EmptyCheckViewModel
//
//@Composable
//fun CheckCard(
//    onclick : () -> Unit,
//    check : EmptyCheck
//){
//    Card(
//        modifier = Modifier
//            .fillMaxWidth()
//            .padding(bottom = 16.dp),
//        shape = RoundedCornerShape(12.dp),
//        colors = CardDefaults.cardColors(
//            containerColor = Color.White
//        )
//    ) {
//        Row(
//            modifier = Modifier.padding(16.dp),
//            verticalAlignment = Alignment.CenterVertically
//        ) {
//            Column(
//                verticalArrangement = Arrangement.spacedBy(6.dp)
//            ) {
//                Text(
//                    text = check.BankName,
//                    style = MaterialTheme.typography.bodyLarge.copy(
//                        fontWeight = FontWeight.Bold,
//                        fontSize = 24.sp
//                    )
//                )
//                Text(
//                    text = check.AccountNumber,
//                    style = MaterialTheme.typography.bodyMedium.copy(
//                        fontWeight = FontWeight.Normal,
//                        fontSize = 20.sp
//                    )
//                )
//
//            }
//            Spacer(modifier = Modifier.weight(1f))
//            Box(
//                modifier = Modifier
//                    .background(
//                        shape = RoundedCornerShape(8.dp),
//                        color = Color(0xFFC2C2C2)
//                    )
//                    .clickable(
//                        onClick = onclick
//                    )
//            ) {
//                Icon(
//                    imageVector = Icons.Default.Edit,
//                    contentDescription = "Edit",
//                    modifier = Modifier
//                        .padding(8.dp)
//                )
//            }
//
//        }
//    }
//}
//
//
//@Composable
//fun MyEmptyChecksScreen(
//    viewModel: EmptyCheckViewModel
//) {
//    var showDialog by remember { mutableStateOf(false) }
//    val emptyChecks by viewModel.emptyChecks.observeAsState(emptyList())
//
//    var selectedEmptyCheck by remember { mutableStateOf<EmptyCheck?>(null) }
//
//
//
//    Scaffold(
//        containerColor = Color(0xFFF5F5F5),
//        topBar = {
//            Icon(
//                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
//                contentDescription = "Profile",
//                modifier = Modifier
//                    .padding(WindowInsets.statusBars.asPaddingValues())
//                    .padding(16.dp)
//            )
//        }
//    ) { innerPadding ->
//        Column(
//            modifier = Modifier.padding(innerPadding)
//                .padding(16.dp)
//        ) {
//            Text(
//                text = "My Empty Checks",
//                style = MaterialTheme.typography.headlineLarge.copy(
//                    fontWeight = FontWeight.Medium,
//                    fontSize = 42.sp
//                )
//            )
//            Spacer(modifier = Modifier.height(16.dp))
//
//            Box(
//                modifier = Modifier
//                    .fillMaxWidth()
//                    .background(
//                        shape = RoundedCornerShape(12.dp),
//                        color = Color(0xFFC2C2C2)
//                    )
//                    .clickable {
//                        selectedEmptyCheck = null
//                        showDialog = true
//                    }
//                    .padding(16.dp),
//                contentAlignment = Alignment.Center
//            ) {
//                Text(
//                    text = "+ Add Empty Check",
//                    style = MaterialTheme.typography.bodyLarge.copy(
//                        fontWeight = FontWeight.Normal,
//                        fontSize = 24.sp
//                    )
//                )
//            }
//
//            Spacer(modifier = Modifier.height(16.dp))
//
//            LazyColumn {
//                item {
//                    Spacer(modifier = Modifier.height(16.dp))
//                }
//                items(emptyChecks){
//                    check ->
//                    CheckCard(
//                        check = check,
//                        onclick = {
//                            selectedEmptyCheck = check
//                            showDialog = true
//                        }
//                    )
//                }
//            }
//        }
//
//        if (showDialog) {
//            AddEmptyCheckDialog(
//                onDismiss = { showDialog = false },
//                onDone = { bankName, accNumber ->
//                    if(selectedEmptyCheck == null){
//                        viewModel.insertEmptyCheck(
//                            EmptyCheck(
//                                BankName = bankName,
//                                AccountNumber = accNumber
//                            )
//                        )
//                    }
//                    else{
//                        viewModel.updateEmptyCheck(
//                            EmptyCheck(
//                                CheckID = selectedEmptyCheck!!.CheckID,
//                                BankName = bankName,
//                                AccountNumber = accNumber
//                            )
//                        )
//                    }
//                    showDialog = false
//                },
//                check = selectedEmptyCheck
//            )
//        }
//    }
//}
//
//@Composable
//fun AddEmptyCheckDialog(
//    onDismiss: () -> Unit,
//    onDone: (String, String) -> Unit,
//    check : EmptyCheck?
//) {
//    var bankName by remember { mutableStateOf(TextFieldValue(check?.BankName?:"")) }
//    var accountNumber by remember { mutableStateOf(TextFieldValue(check?.AccountNumber?:"")) }
//
//    Dialog(onDismissRequest = { onDismiss() }) {
//        Surface(
//            shape = RoundedCornerShape(16.dp),
//            color = Color.White
//        ) {
//            Column(
//                modifier = Modifier
//                    .padding(16.dp)
//                    .fillMaxWidth()
//            ) {
//                Text(
//                    text = "Add Bank Account",
//                    style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold),
//                    modifier = Modifier.padding(bottom = 16.dp)
//                )
//
//                AppTextbox(
//                    heading = "Bank Name",
//                    placeholder = "Enter Bank Name",
//                    enabled = true,
//                    value = bankName,
//                    onValueChange = { bankName = it }
//                    )
//
//
//                AppTextbox(
//                    heading = "Account Number",
//                    placeholder = "Enter Acc Number",
//                    enabled = true,
//                    value = accountNumber,
//                    onValueChange = { accountNumber = it }
//                )
//
//
//                Spacer(modifier = Modifier.height(16.dp))
//
//                Row(
//                    modifier = Modifier.fillMaxWidth(),
//                    horizontalArrangement = Arrangement.SpaceEvenly
//                ) {
//                    Button(
//                        onClick = { onDismiss() },
//                        colors = ButtonDefaults.buttonColors(
//                            containerColor = Color.Black,
//                            contentColor = Color.White
//                        ),
//                        shape = RoundedCornerShape(12.dp),
//                        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 8.dp),
//                        modifier = Modifier.height(40.dp)
//                    ) {
//                        Text(
//                            text = "Cancel"
//                        )
//                    }
//                    Button(
//                        onClick = { onDone(bankName.text, accountNumber.text) },
//                        colors = ButtonDefaults.buttonColors(
//                            containerColor = Color.Black,
//                            contentColor = Color.White
//                        ),
//                        shape = RoundedCornerShape(12.dp),
//                        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 8.dp),
//                        modifier = Modifier.height(40.dp)
//                    ) {
//                        Text(
//                            text = "Done"
//                        )
//                    }
//                }
//            }
//        }
//    }
//}