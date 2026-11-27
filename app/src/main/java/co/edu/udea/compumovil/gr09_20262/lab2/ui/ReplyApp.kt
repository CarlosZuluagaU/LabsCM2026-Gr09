package co.edu.udea.compumovil.gr09_20262.lab2.ui

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import co.edu.udea.compumovil.gr09_20262.lab2.R
import co.edu.udea.compumovil.gr09_20262.lab2.ui.navigation.ReplyDestinations
import co.edu.udea.compumovil.gr09_20262.lab2.ui.screens.EmailDetailScreen
import co.edu.udea.compumovil.gr09_20262.lab2.ui.screens.InboxScreen
import co.edu.udea.compumovil.gr09_20262.lab2.ui.screens.UpdatesScreen

private data class TopLevelRoute(
    val route: String,
    val labelRes: Int,
    val icon: ImageVector
)

@Composable
fun ReplyApp(
    viewModel: ReplyViewModel = viewModel(factory = ReplyViewModel.Factory)
) {
    val navController = rememberNavController()

    val topLevelRoutes = listOf(
        TopLevelRoute(ReplyDestinations.INBOX, R.string.nav_inbox, Icons.Filled.Email),
        TopLevelRoute(ReplyDestinations.UPDATES, R.string.nav_updates, Icons.Filled.Notifications)
    )

    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = backStackEntry?.destination
    val showBottomBar = topLevelRoutes.any { it.route == currentDestination?.route }

    Scaffold(
        bottomBar = {
            if (showBottomBar) {
                NavigationBar {
                    topLevelRoutes.forEach { item ->
                        val selected = currentDestination?.hierarchy?.any { it.route == item.route } == true
                        NavigationBarItem(
                            selected = selected,
                            onClick = {
                                navController.navigate(item.route) {
                                    popUpTo(navController.graph.findStartDestination().id) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            },
                            icon = { Icon(item.icon, contentDescription = null) },
                            label = { Text(stringResource(item.labelRes)) }
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = ReplyDestinations.INBOX,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(ReplyDestinations.INBOX) {
                InboxScreen(
                    viewModel = viewModel,
                    onEmailClick = { id -> navController.navigate(ReplyDestinations.detailRoute(id)) }
                )
            }
            composable(ReplyDestinations.UPDATES) {
                UpdatesScreen(
                    viewModel = viewModel,
                    onEmailClick = { id -> navController.navigate(ReplyDestinations.detailRoute(id)) }
                )
            }
            composable(
                route = ReplyDestinations.DETAIL_ROUTE,
                arguments = listOf(navArgument(ReplyDestinations.DETAIL_ARG) {
                    type = NavType.StringType
                })
            ) { entry ->
                val id = entry.arguments?.getString(ReplyDestinations.DETAIL_ARG)
                EmailDetailScreen(
                    emailId = id,
                    viewModel = viewModel,
                    onBack = { navController.popBackStack() }
                )
            }
        }
    }
}
