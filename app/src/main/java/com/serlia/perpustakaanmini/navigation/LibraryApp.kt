package com.serlia.perpustakaanmini.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.serlia.perpustakaanmini.data.BookRepository
import com.serlia.perpustakaanmini.data.local.LibraryDatabase
import com.serlia.perpustakaanmini.ui.BookDetailScreen
import com.serlia.perpustakaanmini.ui.BookFormScreen
import com.serlia.perpustakaanmini.ui.BookListScreen
import com.serlia.perpustakaanmini.ui.FavoritesScreen
import com.serlia.perpustakaanmini.ui.HomeScreen
import com.serlia.perpustakaanmini.viewmodel.LibraryViewModel
import com.serlia.perpustakaanmini.viewmodel.LibraryViewModelFactory

// MODUL 6
import com.serlia.perpustakaanmini.data.remote.RemoteCatalogRepository
import com.serlia.perpustakaanmini.ui.OnlineCatalogScreen
import com.serlia.perpustakaanmini.ui.OnlineBookDetailScreen
import com.serlia.perpustakaanmini.viewmodel.OnlineCatalogViewModel
import com.serlia.perpustakaanmini.viewmodel.OnlineCatalogViewModelFactory

private const val HOME = "home"
private const val CATALOG = "catalog"
private const val FAVORITES = "favorites"
private const val DETAIL = "detail/{bookId}"
private const val FORM = "form?bookId={bookId}"

// MODUL 6
private const val ONLINE = "online"
private const val ONLINE_DETAIL = "online-detail/{workId}"

private data class MainTab(
    val route: String,
    val label: String,
    val marker: String
)

private val mainTabs = listOf(
    MainTab(HOME, "Beranda", "B"),
    MainTab(CATALOG, "Katalog", "K"),
    MainTab(FAVORITES, "Favorit", "F"),
    MainTab(ONLINE, "Online", "O")
)

@Composable
fun LibraryApp() {
    val appContext = LocalContext.current.applicationContext

    val repository = remember(appContext) {
        BookRepository(
            LibraryDatabase.getInstance(appContext).bookDao()
        )
    }

    val vm: LibraryViewModel = viewModel(
        factory = LibraryViewModelFactory(repository)
    )

    val state by vm.uiState.collectAsStateWithLifecycle()

    // MODUL 6
    val remoteRepository = remember {
        RemoteCatalogRepository.create()
    }

    val onlineVm: OnlineCatalogViewModel = viewModel(
        factory = OnlineCatalogViewModelFactory(remoteRepository)
    )

    val onlineState by onlineVm.uiState.collectAsStateWithLifecycle()

    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route

    fun navigateTab(route: String) {
        navController.navigate(route) {
            popUpTo(navController.graph.findStartDestination().id) {
                saveState = true
            }
            launchSingleTop = true
            restoreState = true
        }
    }

    MaterialTheme {
        Scaffold(bottomBar = {
            if (mainTabs.any { it.route == currentRoute }) {
                NavigationBar {
                    mainTabs.forEach { tab ->
                        NavigationBarItem(
                            selected = currentRoute == tab.route,
                            onClick = { navigateTab(tab.route) },
                            icon = { Text(tab.marker) },
                            label = { Text(tab.label) }
                        )
                    }
                }
            }
        }) { innerPadding ->

            NavHost(
                navController = navController,
                startDestination = HOME,
                modifier = Modifier.padding(innerPadding)
            ) {

                composable(HOME) {
                    HomeScreen(
                        totalBooks = state.books.size,
                        totalFavorites = state.favoriteBooks.size,
                        onOpenCatalog = { navigateTab(CATALOG) },
                        onAddBook = { navController.navigate("form") },
                        onSeedDemo = vm::loadDemoBooks
                    )
                }

                composable(CATALOG) {
                    BookListScreen(
                        books = state.visibleBooks,
                        searchQuery = state.searchQuery,
                        favoriteIds = state.favoriteIds,
                        onQueryChange = vm::updateSearchQuery,
                        onBookClick = {
                            navController.navigate("detail/$it")
                        },
                        onToggleFavorite = vm::toggleFavorite,
                        onAddBook = {
                            navController.navigate("form")
                        }
                    )
                }

                composable(FAVORITES) {
                    FavoritesScreen(
                        favoriteBooks = state.favoriteBooks,
                        onBookClick = {
                            navController.navigate("detail/$it")
                        },
                        onRemoveFavorite = vm::toggleFavorite
                    )
                }

                // MODUL 6: Katalog Online
                composable(ONLINE) {
                    OnlineCatalogScreen(
                        state = onlineState,
                        onQueryChange = onlineVm::updateQuery,
                        onSearch = onlineVm::searchBooks,
                        onBookClick = {
                            navController.navigate("online-detail/$it")
                        }
                    )
                }

                // MODUL 6: Detail Buku Online
                composable(
                    ONLINE_DETAIL,
                    arguments = listOf(navArgument("workId") {
                        type = NavType.StringType
                    })
                ) { entry ->

                    val workId = entry.arguments?.getString("workId")
                    val selected = onlineState.books.firstOrNull {
                        it.workId == workId
                    }

                    OnlineBookDetailScreen(
                        book = selected,
                        onBack = { navController.popBackStack() }
                    )
                }

                // Detail buku lokal
                composable(
                    DETAIL,
                    arguments = listOf(navArgument("bookId") {
                        type = NavType.StringType
                    })
                ) { entry ->

                    val bookId = entry.arguments?.getString("bookId")
                    val book = state.books.firstOrNull {
                        it.id == bookId
                    }

                    BookDetailScreen(
                        book = book,
                        isFavorite = book != null &&
                                book.id in state.favoriteIds,
                        onBack = { navController.popBackStack() },
                        onEdit = {
                            navController.navigate("form?bookId=$it")
                        },
                        onDelete = {
                            vm.deleteBook(it)
                            navController.popBackStack()
                        },
                        onToggleFavorite = vm::toggleFavorite
                    )
                }

                // Form tambah dan edit buku
                composable(
                    FORM,
                    arguments = listOf(navArgument("bookId") {
                        type = NavType.StringType
                        defaultValue = ""
                    })
                ) { entry ->

                    val bookId = entry.arguments
                        ?.getString("bookId").orEmpty()

                    val selected = state.books.firstOrNull {
                        it.id == bookId
                    }

                    if (bookId.isNotEmpty() && selected == null) {
                        Text(
                            if (state.isLoading)
                                "Memuat buku..."
                            else
                                "Buku tidak ditemukan"
                        )
                    } else {
                        BookFormScreen(
                            book = selected,
                            onSave = {
                                vm.saveBook(it)
                                navController.popBackStack()
                            },
                            onCancel = {
                                navController.popBackStack()
                            }
                        )
                    }
                }
            }
        }
    }
}
