package com.serlia.perpustakaanmini.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier

import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraph.Companion.findStartDestination

import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument

import com.serlia.perpustakaanmini.ui.BookDetailScreen
import com.serlia.perpustakaanmini.ui.BookListScreen
import com.serlia.perpustakaanmini.ui.FavoritesScreen
import com.serlia.perpustakaanmini.ui.HomeScreen

import com.serlia.perpustakaanmini.viewmodel.LibraryViewModel

private const val HOME = "home"
private const val CATALOG = "catalog"
private const val FAVORITES = "favorites"
private const val DETAIL = "detail/{bookId}"

private data class MainTab(
    val route: String,
    val label: String,
    val marker: String
)

private val mainTabs = listOf(
    MainTab(HOME, "Beranda", "B"),
    MainTab(CATALOG, "Katalog", "K"),
    MainTab(FAVORITES, "Favorit", "F")
)

@Composable
fun LibraryApp(
    libraryViewModel: LibraryViewModel = viewModel()
) {

    val state by libraryViewModel.uiState
        .collectAsStateWithLifecycle()

    val navController = rememberNavController()

    val backStackEntry by navController
        .currentBackStackEntryAsState()

    val currentRoute = backStackEntry?.destination?.route

    fun navigateToTab(route: String) {

        navController.navigate(route) {

            popUpTo(
                navController.graph.findStartDestination().id
            ) {
                saveState = true
            }

            launchSingleTop = true
            restoreState = true
        }
    }

    Scaffold(
        bottomBar = {

            if (mainTabs.any { it.route == currentRoute }) {

                NavigationBar {

                    mainTabs.forEach { tab ->

                        NavigationBarItem(

                            selected = currentRoute == tab.route,

                            onClick = {
                                navigateToTab(tab.route)
                            },

                            icon = {
                                Text(tab.marker)
                            },

                            label = {
                                Text(tab.label)
                            }
                        )
                    }
                }
            }
        }

    ) { innerPadding ->

        NavHost(
            navController = navController,
            startDestination = HOME,
            modifier = Modifier.padding(innerPadding)
        ) {

            // HALAMAN BERANDA
            composable(HOME) {

                HomeScreen(

                    totalBooks = state.books.size,

                    totalFavorites = state.favoriteBooks.size,

                    onOpenCatalog = {
                        navigateToTab(CATALOG)
                    },

                    onOpenFavorites = {
                        navigateToTab(FAVORITES)
                    }
                )
            }

            // HALAMAN KATALOG
            composable(CATALOG) {


                BookListScreen(

                    books = state.visibleBooks,

                    searchQuery = state.searchQuery,

                    favoriteIds = state.favoriteIds,

                    onlyAvailable = state.onlyAvailable,

                    onOnlyAvailableChange =
                        libraryViewModel::updateOnlyAvailable,

                    onQueryChange =
                        libraryViewModel::updateSearchQuery,

                    onBookClick = { id ->
                        navController.navigate("detail/$id")
                    },

                    onToggleFavorite =
                        libraryViewModel::toggleFavorite
                )

            }

            // HALAMAN FAVORIT
            composable(FAVORITES) {

                FavoritesScreen(

                    favoriteBooks = state.favoriteBooks,

                    onBookClick = { id ->
                        navController.navigate("detail/$id")
                    },

                    onRemoveFavorite =
                        libraryViewModel::toggleFavorite
                )
            }

            // HALAMAN DETAIL BUKU
            composable(

                route = DETAIL,

                arguments = listOf(
                    navArgument("bookId") {
                        type = NavType.StringType
                    }
                )

            ) { entry ->

                val id = entry.arguments?.getString("bookId")

                val book = state.books.firstOrNull {
                    it.id == id
                }

                BookDetailScreen(

                    book = book,

                    isFavorite = book != null &&
                            book.id in state.favoriteIds,

                    onBack = {
                        navController.popBackStack()
                    },

                    onToggleFavorite =
                        libraryViewModel::toggleFavorite
                )
            }
        }
    }
}
