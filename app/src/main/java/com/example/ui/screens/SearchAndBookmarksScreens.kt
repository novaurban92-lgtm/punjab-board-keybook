package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.KeyboardArrowRight
import androidx.compose.material.icons.outlined.Clear
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.BoardClass
import com.example.data.ResolvedBookmark
import com.example.data.SearchResultItem
import com.example.data.StudyContentCategory
import com.example.ui.KeybookUiState
import com.example.ui.components.BadgePill
import com.example.ui.components.BookmarkToggleButton
import com.example.ui.components.EmptyStateIllustration

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun SearchScreen(
    uiState: KeybookUiState,
    onQueryChange: (String) -> Unit,
    onClassFilterChange: (BoardClass?) -> Unit,
    onCategoryFilterChange: (StudyContentCategory?) -> Unit,
    onOpenChapter: (String) -> Unit,
    onOpenPastPaper: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val quickTopics = listOf("Quadratic", "Newton", "Matrices", "Mole", "1973", "Logarithm", "Sound")

    Box(modifier = modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 900.dp)
                .align(Alignment.TopCenter)
                .padding(horizontal = 16.dp)
        ) {
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = "Search Keybook",
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.onBackground
            )
            Spacer(modifier = Modifier.height(10.dp))

            OutlinedTextField(
                value = uiState.searchQuery,
                onValueChange = onQueryChange,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("search_input_field"),
                placeholder = {
                    Text(
                        text = stringResource(id = R.string.search_hint),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Outlined.Search,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary
                    )
                },
                trailingIcon = {
                    if (uiState.searchQuery.isNotEmpty()) {
                        IconButton(
                            onClick = { onQueryChange("") },
                            modifier = Modifier.testTag("search_clear_btn")
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.Clear,
                                contentDescription = "Clear search"
                            )
                        }
                    }
                },
                singleLine = true,
                shape = RoundedCornerShape(16.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = MaterialTheme.colorScheme.surface,
                    unfocusedContainerColor = MaterialTheme.colorScheme.surface
                )
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Class & Category Filter Chips
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                item {
                    FilterChip(
                        selected = uiState.searchClassFilter == null,
                        onClick = { onClassFilterChange(null) },
                        label = { Text("All Classes") }
                    )
                }
                items(BoardClass.entries) { boardClass ->
                    FilterChip(
                        selected = uiState.searchClassFilter == boardClass,
                        onClick = {
                            onClassFilterChange(
                                if (uiState.searchClassFilter == boardClass) null else boardClass
                            )
                        },
                        label = { Text(boardClass.title) }
                    )
                }
                items(StudyContentCategory.entries) { category ->
                    FilterChip(
                        selected = uiState.searchCategoryFilter == category,
                        onClick = {
                            onCategoryFilterChange(
                                if (uiState.searchCategoryFilter == category) null else category
                            )
                        },
                        label = { Text(category.label) }
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            if (uiState.searchQuery.isBlank()) {
                Column(modifier = Modifier.padding(top = 8.dp)) {
                    Text(
                        text = "Popular Topics",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        quickTopics.forEach { topic ->
                            AssistChip(
                                onClick = { onQueryChange(topic) },
                                label = { Text(topic) }
                            )
                        }
                    }
                    EmptyStateIllustration(
                        title = "Search Across 9th & 10th Keybooks",
                        subtitle = "Type any chapter name, formula, MCQ keyword, short question, or BISE board year."
                    )
                }
            } else {
                val results = uiState.searchResults
                if (results.isEmpty()) {
                    EmptyStateIllustration(
                        title = "No Matches Found",
                        subtitle = "Try another keyword or clear your class/type filter chips."
                    )
                } else {
                    Text(
                        text = "${results.size} ${if (results.size == 1) "result" else "results"}",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    LazyColumn(
                        contentPadding = PaddingValues(bottom = 20.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp),
                        modifier = Modifier.fillMaxSize()
                    ) {
                        items(results, key = { "${it.category.name}_${it.id}" }) { item ->
                            SearchResultCard(
                                item = item,
                                onClick = {
                                    when {
                                        item.chapterId != null -> onOpenChapter(item.chapterId)
                                        item.pastPaperId != null -> onOpenPastPaper(item.pastPaperId)
                                    }
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun SearchResultCard(
    item: SearchResultItem,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clip(MaterialTheme.shapes.medium)
            .clickable(onClick = onClick),
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    BadgePill(text = item.category.label)
                    BadgePill(
                        text = "${item.boardClass.title} • ${item.subjectName}",
                        containerColor = MaterialTheme.colorScheme.secondaryContainer,
                        contentColor = MaterialTheme.colorScheme.onSecondaryContainer
                    )
                }
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = item.title,
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = item.snippet,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }
            Icon(
                imageVector = Icons.AutoMirrored.Outlined.KeyboardArrowRight,
                contentDescription = "Open item",
                tint = MaterialTheme.colorScheme.primary
            )
        }
    }
}

@Composable
fun BookmarksScreen(
    uiState: KeybookUiState,
    onToggleBookmark: (String) -> Unit,
    onOpenChapter: (String) -> Unit,
    onOpenPastPaper: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val bookmarks = uiState.resolvedBookmarks

    Box(modifier = modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 900.dp)
                .align(Alignment.TopCenter)
                .padding(horizontal = 16.dp)
        ) {
            Spacer(modifier = Modifier.height(12.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Saved Bookmarks",
                    style = MaterialTheme.typography.headlineMedium,
                    color = MaterialTheme.colorScheme.onBackground
                )
                if (bookmarks.isNotEmpty()) {
                    BadgePill(text = "${bookmarks.size} Saved")
                }
            }
            Spacer(modifier = Modifier.height(12.dp))

            if (bookmarks.isEmpty()) {
                EmptyStateIllustration(
                    title = stringResource(id = R.string.bookmarks_empty_title),
                    subtitle = stringResource(id = R.string.bookmarks_empty_body)
                )
            } else {
                LazyColumn(
                    contentPadding = PaddingValues(bottom = 20.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                    modifier = Modifier.fillMaxSize()
                ) {
                    items(bookmarks, key = { it.bookmarkId }) { bookmark ->
                        BookmarkCard(
                            bookmark = bookmark,
                            onRemove = { onToggleBookmark(bookmark.bookmarkId) },
                            onOpen = {
                                when {
                                    bookmark.chapterId != null -> onOpenChapter(bookmark.chapterId)
                                    bookmark.pastPaperId != null -> onOpenPastPaper(bookmark.pastPaperId)
                                }
                            }
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun BookmarkCard(
    bookmark: ResolvedBookmark,
    onRemove: () -> Unit,
    onOpen: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("saved_bookmark_${bookmark.bookmarkId}")
            .clip(MaterialTheme.shapes.medium)
            .clickable(onClick = onOpen),
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 14.dp, top = 12.dp, bottom = 12.dp, end = 6.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    BadgePill(text = bookmark.category.label)
                    BadgePill(
                        text = bookmark.boardClass.title,
                        containerColor = MaterialTheme.colorScheme.secondaryContainer,
                        contentColor = MaterialTheme.colorScheme.onSecondaryContainer
                    )
                }
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = bookmark.title,
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = bookmark.subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }
            BookmarkToggleButton(
                isBookmarked = true,
                onToggle = onRemove,
                contentDescription = "Remove bookmark"
            )
        }
    }
}
