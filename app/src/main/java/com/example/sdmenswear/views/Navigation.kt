package com.example.sdmenswear.views

import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.core.tween
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.runtime.Composable
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.sdmenswear.viewModel.MainViewModel
import kotlinx.serialization.Serializable

@Serializable
object homeScreen


@Serializable
object bankDetails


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

@Serializable
object pendingInvoices


@Composable
fun NavController(
    innerPadding: PaddingValues
){
    val navController = rememberNavController()
    val viewModel : MainViewModel = hiltViewModel()

    NavHost(
        navController = navController,
        startDestination = homeScreen
    ){
        composable<homeScreen>(
            enterTransition = {
                slideInHorizontally(
                    initialOffsetX = { -it },
                    animationSpec = tween(300)
                )
            },
            exitTransition = {
                slideOutHorizontally(
                    targetOffsetX = { -it },
                    animationSpec = tween(300)
                )
            }
        ){
            HomeScreen(
                innerPadding = innerPadding,
                navigateToBankDetails = {
                    navController.navigate(bankDetails)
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
                navigateToPendingInvoices = {
                    navController.navigate(pendingInvoices)
                },
                viewModel = viewModel,

            )
        }
//        composable<personalDetails>{
//            PersonalDetailsScreen(
//                navigateToProfile = {
//                    navController.navigate(profile)
//                }
//            )
//        }

//        composable<profile>{
//            ProfileScreen(
//                navigation = {
//                    when(it){
//                        "personalDetails" -> {
//                            navController.navigate(personalDetails)
//                        }
//                        "bankDetails" -> {
//                            navController.navigate(bankDetails)
//                        }
////                        "checkDetails" -> {
////                            navController.navigate(checkDetails)
////                        }
//                        "settings" -> {
//                        }
//                    }
//                },
//                onBack = {
//                    navController.popBackStack()
//                }
//            )
//        }

        composable<bankDetails>(
            enterTransition = {
                slideInHorizontally(
                    initialOffsetX = { it },
                    animationSpec = tween(300)
                )
            },
            exitTransition = {
                slideOutHorizontally(
                    targetOffsetX = { it },
                    animationSpec = tween(300)
                )
            }
        ){
            MyBankAccountsScreen(
                viewModel = viewModel,
                navigateToHomeScreen = {
                    navController.navigate(homeScreen){
                        popUpTo(navController.graph.id){
                            inclusive = true
                        }
                    }
                }
            )
        }


        composable<suppliers>(
            enterTransition = {
                when (initialState.destination.route) {
                    "com.example.sdmenswear.views.addEditSupplier" -> {
                        // Coming back from addEditSupplier - slide in from left
                        slideInHorizontally(
                            initialOffsetX = { -it },
                            animationSpec = tween(300)
                        )
                    }
                    else -> {
                        // Coming from other screens - slide in from right
                        slideInHorizontally(
                            initialOffsetX = { it },
                            animationSpec = tween(300)
                        )
                    }
                }
            },
            exitTransition = {
                when (targetState.destination.route) {
                    "com.example.sdmenswear.views.addEditSupplier" -> {
                        // Going to addEditSupplier - slide out to left
                        slideOutHorizontally(
                            targetOffsetX = { -it },
                            animationSpec = tween(300)
                        )
                    }
                    else -> {
                        // Going to other screens - slide out to right
                        slideOutHorizontally(
                            targetOffsetX = { it },
                            animationSpec = tween(300)
                        )
                    }
                }
            }
        ){
            SuppliersScreen(
                navigateToSupplierDetails = {
                    navController.navigate(supplierDetails)
                },
                navigateToAddEditSupplier = {
                    navController.navigate(addEditSupplier)
                },
                viewModel = viewModel,
                navigateToHomeScreen = {
                    navController.navigate(homeScreen){
                        popUpTo(navController.graph.id){
                            inclusive = true
                        }
                    }
                }
            )
        }
        composable<supplierDetails>(
            enterTransition = {
                slideInHorizontally(
                    initialOffsetX = { it },
                    animationSpec = tween(300)
                )
            },
            exitTransition = {
                slideOutHorizontally(
                    targetOffsetX = { it },
                    animationSpec = tween(300)
                )
            }
        ){
            SupplierScreen(
                navigateToAddEditSupplier = {
                    navController.navigate(addEditSupplier)
                },
                viewModel = viewModel,
                navigateToShowEditInvoice = {
                    navController.navigate(showEditInvoice)
                },
                navigateToSuppliersScreen = {
                    navController.navigate(suppliers)
                }
            )
        }

        composable<showEditInvoice>(
            enterTransition = {
                slideInHorizontally(
                    initialOffsetX = { it },
                    animationSpec = tween(300)
                )
            },
            exitTransition = {
                slideOutHorizontally(
                    targetOffsetX = { it },
                    animationSpec = tween(300)
                )
            }
        ){
            ShowEditInvoice(
                viewModel = viewModel,
                navigateToSupplierDetailsScreen = {
                    navController.navigate(supplierDetails)
                },
                onAndroidBackClicked = {
                    navController.popBackStack()
                },
            )
        }
        composable<addInvoice>(
            enterTransition = {
                slideInHorizontally(
                    initialOffsetX = { it },
                    animationSpec = tween(300)
                )
            },
            exitTransition = {
                slideOutHorizontally(
                    targetOffsetX = { it },
                    animationSpec = tween(300)
                )
            }
        ){
            AddInvoiceScreen(
                navigateToSearchScreen = {
                    navController.navigate(searchScreen)
                },
                viewModel = viewModel,
                navigateToHomeScreen = {
                    navController.navigate(homeScreen){
                        popUpTo(navController.graph.id){
                            inclusive = true
                        }
                    }
                }
            )
        }

        composable<addPayment>(
            enterTransition = {
                slideInHorizontally(
                    initialOffsetX = { it },
                    animationSpec = tween(300)
                )
            },
            exitTransition = {
                slideOutHorizontally(
                    targetOffsetX = { it },
                    animationSpec = tween(300)
                )
            }
        ){
            AddPaymentScreen(
                viewModel = viewModel,
                navigateToSearchScreen = {
                    navController.navigate(searchScreen)
                },
                navigateToHomeScreen = {
                    navController.navigate(homeScreen){
                        popUpTo(navController.graph.id){
                            inclusive = true
                        }
                    }
                }
            )
        }

        composable<addEditSupplier>(
            enterTransition = {
                slideInHorizontally(
                    initialOffsetX = { it },
                    animationSpec = tween(300)
                )
            },
            exitTransition = {
                slideOutHorizontally(
                    targetOffsetX = { it },
                    animationSpec = tween(300)
                )
            }
        ){
            SupplierDetailsScreen(
                viewModel = viewModel,
                navigateToSuppliersScreen = {
                    navController.popBackStack()
                }
            )
        }

        composable <searchScreen>(
            enterTransition = {
                slideInHorizontally(
                    initialOffsetX = { it },
                    animationSpec = tween(300)
                )
            },
            exitTransition = {
                slideOutHorizontally(
                    targetOffsetX = { it },
                    animationSpec = tween(300)
                )
            }
        ){
            SearchScreen(
                viewModel = viewModel,
                onBack = {
                    navController.popBackStack()
                },
            )
        }

        composable<pendingInvoices>(
            enterTransition = {
                slideInHorizontally(
                    initialOffsetX = { it },
                    animationSpec = tween(300)
                )
            },
            exitTransition = {
                slideOutHorizontally(
                    targetOffsetX = { it },
                    animationSpec = tween(300)
                )
            }
        ){
            PendingInvoicesScreen(
                innerPadding = innerPadding,
                navigateBack = {
                    navController.popBackStack()
                },
                navigateToShowEditInvoice = {
                    navController.navigate(showEditInvoice)
                },
                viewModel = viewModel
            )
        }
    }
}
