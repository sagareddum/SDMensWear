package com.example.sdmenswear.views

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.sdmenswear.Model.entity.Supplier
import com.example.sdmenswear.R
import com.example.sdmenswear.viewModel.MainViewModel


@Composable
fun SupplierCard(
    supplier: Supplier,
    onClick: () -> Unit,
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
            .clickable(
                onClick = onClick
            ),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(8.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        )

    ) {
        Column(modifier = Modifier.padding(16.dp)) {

            // Header - Name & Location
            Column(
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = supplier.Name,
                    style = MaterialTheme.typography.headlineSmall.copy(
                        fontWeight = FontWeight.Bold,
                        fontSize = 24.sp
                    )
                )
                Text(
                    text = supplier.City?:"-",
                    style = MaterialTheme.typography.bodyMedium.copy(
                        fontWeight = FontWeight.Medium,
                        fontSize = 18.sp,
                        color = Color.DarkGray // slightly darker as requested
                    )
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Divider for separation
            HorizontalDivider(thickness = 1.dp, color = Color(0xFFE0E0E0))

            Spacer(modifier = Modifier.height(12.dp))

            // Info Rows
            InfoRow(
                label = "Opening Balance",
                value = "₹${formatIndianAmount(supplier.OpeningBalance.toString())}"
            )

            Spacer(modifier = Modifier.height(8.dp))

            InfoRow(
                label = "Remaining Amount",
                value = "₹${formatIndianAmount(supplier.RemainingAmount.toString())}"
            )
        }
    }
}

@Composable
fun InfoRow(label: String, value: String) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.fillMaxWidth()
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodySmall.copy(
                fontSize = 14.sp,
                color = Color.Gray
            )
        )
        Spacer(modifier = Modifier.weight(1f))
        Text(
            text = value,
            style = MaterialTheme.typography.bodyLarge.copy(
                fontSize = 20.sp,
                fontWeight = FontWeight.Medium
            )
        )
    }
}


@Composable
fun SuppliersScreen(
    navigateToSupplierDetails: () -> Unit,
    navigateToAddEditSupplier: () -> Unit,
    navigateToHomeScreen: () -> Unit,
    viewModel: MainViewModel
){
    val suppliers by viewModel.suppliers.observeAsState(emptyList())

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
                        navigateToHomeScreen()
                    }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .padding(16.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth(),
                verticalAlignment = Alignment.Bottom,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "Suppliers",
                    style = MaterialTheme.typography.headlineLarge.copy(
                        fontWeight = FontWeight.Medium,
                        fontSize = 48.sp
                    )
                )
                Button(
                    onClick = {
                        viewModel.updateSelectedSupplier(null)
                        navigateToAddEditSupplier()
                              },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.Black,
                        contentColor = Color.White
                    ),
                    shape = RoundedCornerShape(12.dp),
                    contentPadding = PaddingValues(horizontal = 20.dp, vertical = 8.dp),
                    modifier = Modifier.height(40.dp)
                ) {
                    Text(
                        text = "ADD"
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            if(suppliers.isEmpty()){
                Column(
                    modifier = Modifier
                        .fillMaxSize(),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    EmptyContent(
                        onAddClick = navigateToAddEditSupplier,
                        description = "No Suppliers Added",
                        type = "Supplier",
                        icon = painterResource(id = R.drawable.person)
                    )
                }
            }
            else{
                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.background(Color.White).fillMaxHeight()
                ) {
                    items(suppliers) { supplier ->
                        SupplierCard(
                            supplier = supplier,
                            onClick = {
                                viewModel.updateSelectedSupplier(supplier.SupplierID)
                                navigateToSupplierDetails()
                            }
                        )
                    }
                }
            }
        }
    }
}
