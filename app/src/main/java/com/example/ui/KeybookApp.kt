package com.example.ui

import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.Description
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.MenuBook
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material.icons.filled.Description
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.R
import com.example.ui.screens.BookmarksScreen
import com.example.ui.screens.ChapterDetailScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.PastPaperDetailScreen
import com.example.ui.screens.PrepScreen
import com.example.ui.screens.SearchScreen
import com.example.ui.screens.SubjectChaptersScreen
import com.example.ui.screens.SubjectsScreen

object KeybookRoutes {
    const val HOME = "home"
    const val SUBJECTS = "subjects"
    const val PREP_BASE = "prep"
    const val PREP = "prep?mode={mode}"
    const val SEARCH = "search"
    const val BOOKMARKS = "bookmarks"
    const val SUBJECT_CHAPTERS = "subject/{subjectId}"
    const val CHAPTER_DETAIL = "chapter/{chapterId}"
    const val PAST_PAPER_DETAIL = "paper/{paperId}"

    fun prepRoute(mode: Int = 0): String = "prep?mode=$mode"
    fun subjectRoute(subjectId: String): String = "subject/$subjectId"
    fun chapterRoute(chapterId: String): String = "chapter/$chapterId"
    fun pastPaperRoute(paperId: String): String = "paper/$paperId"
}

private enum class TopLevelTab(
    val route: String,
    val matchPrefix: String,
    val labelRes: Int,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val testTag: String
) {
    HOME(
        route = KeybookRoutes.HOME,
        matchPrefix = KeybookRoutes.HOME,
        labelRes = R.string.nav_home,
        selectedIcon = Icons.Filled.Home,
        unselectedIcon = Icons.Outlined.Home,
        testTag = "nav_home"
    ),
    SUBJECTS(
        route = KeybookRoutes.SUBJECTS,
        matchPrefix = KeybookRoutes.SUBJECTS,
        labelRes = R.string.nav_subjects,
        selectedIcon = Icons.Filled.MenuBook,
        unselectedIcon = Icons.Outlined.MenuBook,
        testTag = "nav_subjects"
    ),
    PREP(
        route = KeybookRoutes.prepRoute(0),
        matchPrefix = KeybookRoutes.PREP_BASE,
        labelRes = R.string.nav_prep,
        selectedIcon = Icons.Filled.Description,
        unselectedIcon = Icons.Outlined.Description,
        testTag = "nav_prep"
    ),
    SEARCH(
        route = KeybookRoutes.SEARCH,
        matchPrefix = KeybookRoutes.SEARCH,
        labelRes = R.string.nav_search,
        selectedIcon = Icons.Filled.Search,
        unselectedIcon = Icons.Outlined.Search,
        testTag = "nav_search"
    ),
    BOOKMARKS(
        route = KeybookRoutes.BOOKMARKS,
        matchPrefix = KeybookRoutes.BOOKMARKS,
        labelRes = R.string.nav_bookmarks,
        selectedIcon = Icons.Filled.Bookmark,
        unselectedIcon = Icons.Outlined.BookmarkBorder,
        testTag = "nav_bookmarks"
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun KeybookApp(
    viewModel: KeybookViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = backStackEntry?.destination
    val currentRoute = currentDestination?.route.orEmpty()

    val isTopLevelScreen = TopLevelTab.entries.any { tab ->
        currentRoute == tab.route || currentRoute.startsWith("${tab.matchPrefix}?") || currentRoute == tab.matchPrefix
    }

    fun navigateTopLevel(route: String) {
        navController.navigate(route) {
            popUpTo(navController.graph.findStartDestination().id) {
                saveState = true
            }
            launchSingleTop = true
            restoreState = true
        }
    }

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val useNavigationRail = maxWidth >= 640.dp

        Scaffold(
            modifier = Modifier.fillMaxSize(),
            contentWindowInsets = WindowInsets.safeDrawing,
            topBar = {
                if (isTopLevelScreen) {
                    CenterAlignedTopAppBar(
                        title = {
                            Text(
                                text = stringResource(id = R.string.app_name),
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary
                            )
                        },
                        colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                            containerColor = MaterialTheme.colorScheme.surface
                        )
                    )
                }
            },
            bottomBar = {
                if (isTopLevelScreen && !useNavigationRail) {
                    NavigationBar(
                        containerColor = MaterialTheme.colorScheme.surface,
                        tonalElevation = 3.dp
                    ) {
                        TopLevelTab.entries.forEach { tab ->
                            val selected = currentDestination?.hierarchy?.any {
                                val r = it.route.orEmpty()
                                r == tab.route || r.startsWith("${tab.matchPrefix}?") || r == tab.matchPrefix
                            } == true
                            NavigationBarItem(
                                selected = selected,
                                onClick = { navigateTopLevel(tab.route) },
                                modifier = Modifier.testTag(tab.testTag),
                                icon = {
                                    TabIconWithOptionalBadge(
                                        tab = tab,
                                        selected = selected,
                                        bookmarkCount = uiState.bookmarkedIds.size
                                    )
                                },
                                label = {
                                    Text(
                                        text = stringResource(id = tab.labelRes),
                                        style = MaterialTheme.typography.labelSmall,
                                        maxLines = 1
                                    )
                                },
                                colors = NavigationBarItemDefaults.colors(
                                    selectedIconColor = MaterialTheme.colorScheme.primary,
                                    selectedTextColor = MaterialTheme.colorScheme.primary,
                                    indicatorColor = MaterialTheme.colorScheme.primaryContainer
                                )
                            )
                        }
                    }
                }
            }
        ) { innerPadding ->
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                if (isTopLevelScreen && useNavigationRail) {
                    NavigationRail(
                        containerColor = MaterialTheme.colorScheme.surface
                    ) {
                        TopLevelTab.entries.forEach { tab ->
                            val selected = currentDestination?.hierarchy?.any {
                                val r = it.route.orEmpty()
                                r == tab.route || r.startsWith("${tab.matchPrefix}?") || r == tab.matchPrefix
                            } == true
                            NavigationRailItem(
                                selected = selected,
                                onClick = { navigateTopLevel(tab.route) },
                                modifier = Modifier.testTag(tab.testTag),
                                icon = {
                                    TabIconWithOptionalBadge(
                                        tab = tab,
                                        selected = selected,
                                        bookmarkCount = uiState.bookmarkedIds.size
                                    )
                                },
                                label = {
                                    Text(
                                        text = stringResource(id = tab.labelRes),
                                        style = MaterialTheme.typography.labelSmall
                                    )
                                },
                                colors = NavigationRailItemDefaults.colors(
                                    selectedIconColor = MaterialTheme.colorScheme.primary,
                                    selectedTextColor = MaterialTheme.colorScheme.primary,
                                    indicatorColor = MaterialTheme.colorScheme.primaryContainer
                                )
                            )
                        }
                    }
                }

                NavHost(
                    navController = navController,
                    startDestination = KeybookRoutes.HOME,
                    modifier = Modifier.weight(1f)
                ) {
                    composable(KeybookRoutes.HOME) {
                        HomeScreen(
                            uiState = uiState,
                            onSelectClassAndOpenSubjects = { boardClass ->
                                viewModel.selectClass(boardClass)
                                navigateTopLevel(KeybookRoutes.SUBJECTS)
                            },
                            onOpenSubject = { subjectId ->
                                navController.navigate(KeybookRoutes.subjectRoute(subjectId))
                            },
                            onOpenSearch = { navigateTopLevel(KeybookRoutes.SEARCH) },
                            onOpenImportantQuestions = { navigateTopLevel(KeybookRoutes.prepRoute(0)) },
                            onOpenPastPapers = { navigateTopLevel(KeybookRoutes.prepRoute(1)) },
                            onOpenBookmarks = { navigateTopLevel(KeybookRoutes.BOOKMARKS) }
                        )
                    }

                    composable(KeybookRoutes.SUBJECTS) {
                        SubjectsScreen(
                            uiState = uiState,
                            onSelectClass = viewModel::selectClass,
                            onOpenSubject = { subjectId ->
                                navController.navigate(KeybookRoutes.subjectRoute(subjectId))
                            }
                        )
                    }

                    composable(
                        route = KeybookRoutes.PREP,
                        arguments = listOf(
                            navArgument("mode") {
                                type = NavType.IntType
                                defaultValue = 0
                            }
                        )
                    ) { entry ->
                        val initialMode = entry.arguments?.getInt("mode") ?: 0
                        PrepScreen(
                            uiState = uiState,
                            initialMode = initialMode,
                            onSelectClass = viewModel::setPrepClassFilter,
                            onSelectSubjectFilter = viewModel::setPrepSubjectFilter,
                            onToggleBookmark = viewModel::toggleBookmark,
                            onOpenChapter = { chapterId ->
                                navController.navigate(KeybookRoutes.chapterRoute(chapterId))
                            },
                            onOpenPastPaper = { paperId ->
                                navController.navigate(KeybookRoutes.pastPaperRoute(paperId))
                            }
                        )
                    }

                    composable(KeybookRoutes.SEARCH) {
                        SearchScreen(
                            uiState = uiState,
                            onQueryChange = viewModel::updateSearchQuery,
                            onClassFilterChange = viewModel::setSearchClassFilter,
                            onCategoryFilterChange = viewModel::setSearchCategoryFilter,
                            onOpenChapter = { chapterId ->
                                navController.navigate(KeybookRoutes.chapterRoute(chapterId))
                            },
                            onOpenPastPaper = { paperId ->
                                navController.navigate(KeybookRoutes.pastPaperRoute(paperId))
                            }
                        )
                    }

                    composable(KeybookRoutes.BOOKMARKS) {
                        BookmarksScreen(
                            uiState = uiState,
                            onToggleBookmark = viewModel::toggleBookmark,
                            onOpenChapter = { chapterId ->
                                navController.navigate(KeybookRoutes.chapterRoute(chapterId))
                            },
                            onOpenPastPaper = { paperId ->
                                navController.navigate(KeybookRoutes.pastPaperRoute(paperId))
                            }
                        )
                    }

                    composable(
                        route = KeybookRoutes.SUBJECT_CHAPTERS,
                        arguments = listOf(navArgument("subjectId") { type = NavType.StringType })
                    ) { entry ->
                        val subjectId = entry.arguments?.getString("subjectId").orEmpty()
                        SubjectChaptersScreen(
                            subjectId = subjectId,
                            uiState = uiState,
                            onBack = { navController.popBackStack() },
                            onOpenChapter = { chapterId ->
                                navController.navigate(KeybookRoutes.chapterRoute(chapterId))
                            },
                            onToggleBookmark = viewModel::toggleBookmark,
                            onToggleChapterCompleted = viewModel::toggleChapterCompleted
                        )
                    }

                    composable(
                        route = KeybookRoutes.CHAPTER_DETAIL,
                        arguments = listOf(navArgument("chapterId") { type = NavType.StringType })
                    ) { entry ->
                        val chapterId = entry.arguments?.getString("chapterId").orEmpty()
                        ChapterDetailScreen(
                            chapterId = chapterId,
                            uiState = uiState,
                            onBack = { navController.popBackStack() },
                            onToggleBookmark = viewModel::toggleBookmark,
                            onToggleChapterCompleted = viewModel::toggleChapterCompleted,
                            onSelectMcqAnswer = viewModel::selectMcqAnswer,
                            onResetMcqQuiz = viewModel::resetMcqQuiz
                        )
                    }

                    composable(
                        route = KeybookRoutes.PAST_PAPER_DETAIL,
                        arguments = listOf(navArgument("paperId") { type = NavType.StringType })
                    ) { entry ->
                        val paperId = entry.arguments?.getString("paperId").orEmpty()
                        PastPaperDetailScreen(
                            paperId = paperId,
                            uiState = uiState,
                            onBack = { navController.popBackStack() },
                            onToggleBookmark = viewModel::toggleBookmark,
                            onSelectMcqAnswer = viewModel::selectMcqAnswer
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun TabIconWithOptionalBadge(
    tab: TopLevelTab,
    selected: Boolean,
    bookmarkCount: Int
) {
    val icon = if (selected) tab.selectedIcon else tab.unselectedIcon
    if (tab == TopLevelTab.BOOKMARKS && bookmarkCount > 0) {
        BadgedBox(
            badge = {
                Badge(
                    containerColor = MaterialTheme.colorScheme.primary,
                    contentColor = MaterialTheme.colorScheme.onPrimary
                ) {
                    Text(if (bookmarkCount > 99) "99+" else bookmarkCount.toString())
                }
            }
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                modifier = Modifier.size(22.dp)
            )
        }
    } else {
        Icon(
            imageVector = icon,
            contentDescription = null,
            modifier = Modifier.size(22.dp)
        )
    }
}
