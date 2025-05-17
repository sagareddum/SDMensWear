package com.example.sdmenswear.views

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.runtime.Composable
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.sdmenswear.viewModel.BankAccountViewModel
import com.example.sdmenswear.viewModel.EmptyCheckViewModel
import com.example.sdmenswear.viewModel.InvoiceViewModel
import com.example.sdmenswear.viewModel.PaymentViewModel
import com.example.sdmenswear.viewModel.SearchScreenViewmodel
import com.example.sdmenswear.viewModel.SupplierViewModel
import kotlinx.serialization.Serializable

@Serializable
object homeScreen

@Serializable
object personalDetails

@Serializable
object profile

@Serializable
object bankDetails

@Serializable
object checkDetails

@Serializable
object suppliers

@Serializable
object supplierDetails

@Serializable
object showEditInvoice

@Serializable
object addInvoice

@Serializable
object addPayment

@Serializable
object addEditSupplier

@Serializable
object searchScreen

@Composable
fun NavController(
    innerPadding: PaddingValues
){
    val navController = rememberNavController()
    val bankAccountViewModel : BankAccountViewModel = hiltViewModel()
    val supplierViewModel : SupplierViewModel = hiltViewModel()
//    val emptyCheckViewModel : EmptyCheckViewModel = hiltViewModel()
    val searchScreenViewmodel : SearchScreenViewmodel = hiltViewModel()
    val invoiceViewModel : InvoiceViewModel = hiltViewModel()
    val paymentViewModel : PaymentViewModel = hiltViewModel()

    NavHost(
        navController = navController,
        startDestination = homeScreen
    ){
        composable<homeScreen>{
            HomeScreen(
                innerPadding = innerPadding,
                navigateToProfile = {
                    navController.navigate(profile)
                },
                navigateToSuppliers = {
                    navController.navigate(suppliers)
                },
                navigateToShowEditInvoice = {
                    navController.navigate(showEditInvoice)
                },
                navigateToAddInvoice = {
                    navController.navigate(addInvoice)
                },
                navigateToAddPayment = {
                    navController.navigate(addPayment)
                },
                invoiceViewModel = invoiceViewModel,
                supplierViewModel = supplierViewModel,
                bankAccountViewModel = bankAccountViewModel
            )
        }
        composable<personalDetails>{
            PersonalDetailsScreen()
        }

        composable<profile>{
            ProfileScreen(
                navigation = { it ->
                    when(it){
                        "personalDetails" -> {
                            navController.navigate(personalDetails)
                        }
                        "bankDetails" -> {
                            navController.navigate(bankDetails)
                        }
                        "checkDetails" -> {
                            navController.navigate(checkDetails)
                        }
                        "settings" -> {
                        }
                    }
                }
            )
        }

        composable<bankDetails>{
            MyBankAccountsScreen(
                viewModel = bankAccountViewModel
            )
        }

//        composable<checkDetails>{
//            MyEmptyChecksScreen(
//                viewModel = emptyCheckViewModel
//            )
//        }

        composable<suppliers>{
            SuppliersScreen(
                navigateToSupplierDetails = {
                    navController.navigate(supplierDetails)
                },
                navigateToAddEditSupplier = {
                    navController.navigate(addEditSupplier)
                },
                viewModel = supplierViewModel
            )
        }
        composable<supplierDetails>{
            SupplierScreen(
                navigateToAddEditSupplier = {
                    navController.navigate(addEditSupplier)
                },
                viewModel = supplierViewModel,
                invoiceViewModel = invoiceViewModel,
                navigateToShowEditInvoice = {
                    navController.navigate(showEditInvoice)
                }
            )
        }

        composable<showEditInvoice>{
            ShowEditInvoive(
                viewModel = invoiceViewModel,
                supplierViewModel = supplierViewModel
            )
        }
        composable<addInvoice>{
            AddInvoiceScreen(
                searchScreenViewmodel = searchScreenViewmodel,
                navigateToSearchScreen = {
                    navController.navigate(searchScreen)
                },
                viewModel = invoiceViewModel,
                supplierViewModel = supplierViewModel
            )
        }

        composable<addPayment>{
            AddPaymentScreen(
                viewModel = paymentViewModel,
                supplierViewModel = supplierViewModel,
                searchScreenViewmodel = searchScreenViewmodel,
                navigateToSearchScreen = {
                    navController.navigate(searchScreen)
                },
                bankAccountViewModel = bankAccountViewModel
            )
        }

        composable<addEditSupplier>{
            SupplierDetailsScreen(
                viewModel = supplierViewModel
            )
        }

        composable <searchScreen>{
            SearchScreen(
                viewModel = searchScreenViewmodel,
                onBack = {
                    navController.popBackStack()
                },
                supplierViewModel = supplierViewModel,
                bankAccountViewModel = bankAccountViewModel,
            )
        }
    }
}

