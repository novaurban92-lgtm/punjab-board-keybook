package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.outlined.Lightbulb
import androidx.compose.material.icons.outlined.RadioButtonUnchecked
import androidx.compose.material.icons.outlined.Refresh
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.ScrollableTabRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.KeybookCatalog
import com.example.data.StudyNote
import com.example.ui.KeybookUiState
import com.example.ui.components.BadgePill
import com.example.ui.components.BookmarkToggleButton
import com.example.ui.components.McqInteractiveCard
import com.example.ui.components.QuestionAnswerCard
import com.example.ui.components.SolvedExerciseCard
import com.example.ui.theme.ImportantAmber
import com.example.ui.theme.ImportantAmberContainer
import com.example.ui.theme.SuccessGreen

private enum class ChapterTab(val title: String) {
    NOTES("Notes"),
    SOLVED_EXERCISES("Solved Ex."),
    MCQS("MCQs"),
    SHORT_QUESTIONS("Short Qs"),
    LONG_QUESTIONS("Long Qs"),
    IMPORTANT("Important")
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChapterDetailScreen(
    chapterId: String,
    uiState: KeybookUiState,
    onBack: () -> Unit,
    onToggleBookmark: (String) -> Unit,
    onToggleChapterCompleted: (String) -> Unit,
    onSelectMcqAnswer: (String, Int) -> Unit,
    onResetMcqQuiz: (List<String>) -> Unit,
    modifier: Modifier = Modifier
) {
    val pair = KeybookCatalog.getChapterById(chapterId)
    var selectedTabIndex by rememberSaveable(chapterId) { mutableIntStateOf(0) }
    val tabs = ChapterTab.entries

    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = pair?.let { "Ch ${it.second.number}: ${it.second.title}" } ?: "Chapter",
                            style = MaterialTheme.typography.titleMedium,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        if (pair != null) {
                            Text(
                                text = "${pair.first.boardClass.title} • ${pair.first.name}",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("chapter_back_btn")) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Outlined.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                },
                actions = {
                    if (pair != null) {
                        val isCompleted = pair.second.id in uiState.completedChapterIds
                        val isBookmarked = pair.second.id in uiState.bookmarkedIds
                        IconButton(
                            onClick = { onToggleChapterCompleted(pair.second.id) },
                            modifier = Modifier.testTag("chapter_complete_btn")
                        ) {
                            Icon(
                                imageVector = if (isCompleted) Icons.Filled.CheckCircle else Icons.Outlined.RadioButtonUnchecked,
                                contentDescription = if (isCompleted) "Marked revised" else "Mark revised",
                                tint = if (isCompleted) SuccessGreen else MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        BookmarkToggleButton(
                            isBookmarked = isBookmarked,
                            onToggle = { onToggleBookmark(pair.second.id) },
                            contentDescription = if (isBookmarked) "Remove chapter bookmark" else "Bookmark chapter",
                            modifier = Modifier.testTag("chapter_detail_bookmark_btn")
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surface
                )
            )
        }
    ) { innerPadding ->
        if (pair == null) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                contentAlignment = Alignment.Center
            ) {
                Text("Chapter not found.")
            }
        } else {
            val chapter = pair.second
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                ScrollableTabRow(
                    selectedTabIndex = selectedTabIndex,
                    containerColor = MaterialTheme.colorScheme.surface,
                    contentColor = MaterialTheme.colorScheme.primary,
                    edgePadding = 12.dp
                ) {
                    tabs.forEachIndexed { index, tab ->
                        Tab(
                            selected = selectedTabIndex == index,
                            onClick = { selectedTabIndex = index },
                            modifier = Modifier.testTag("chapter_tab_${tab.name.lowercase()}"),
                            text = {
                                Text(
                                    text = tab.title,
                                    style = MaterialTheme.typography.labelLarge
                                )
                            }
                        )
                    }
                }

                Box(modifier = Modifier.fillMaxSize()) {
                    LazyColumn(
                        modifier = Modifier
                            .fillMaxSize()
                            .widthIn(max = 860.dp)
                            .align(Alignment.TopCenter),
                        contentPadding = PaddingValues(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        when (tabs[selectedTabIndex]) {
                            ChapterTab.NOTES -> {
                                item {
                                    Surface(
                                        modifier = Modifier.fillMaxWidth(),
                                        shape = MaterialTheme.shapes.medium,
                                        color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.6f)
                                    ) {
                                        Column(modifier = Modifier.padding(14.dp)) {
                                            Text(
                                                text = "Chapter Overview",
                                                style = MaterialTheme.typography.labelMedium,
                                                color = MaterialTheme.colorScheme.primary
                                            )
                                            Spacer(modifier = Modifier.height(4.dp))
                                            Text(
                                                text = chapter.summary,
                                                style = MaterialTheme.typography.bodyMedium,
                                                color = MaterialTheme.colorScheme.onPrimaryContainer
                                            )
                                        }
                                    }
                                }
                                itemsIndexed(chapter.notes, key = { _, n -> n.id }) { _, note ->
                                    StudyNoteCard(note = note)
                                }
                            }

                            ChapterTab.SOLVED_EXERCISES -> {
                                itemsIndexed(chapter.solvedExercises, key = { _, ex -> ex.id }) { _, exercise ->
                                    SolvedExerciseCard(
                                        exercise = exercise,
                                        isBookmarked = exercise.id in uiState.bookmarkedIds,
                                        onToggleBookmark = { onToggleBookmark(exercise.id) }
                                    )
                                }
                            }

                            ChapterTab.MCQS -> {
                                item {
                                    val answeredCount = chapter.mcqs.count { it.id in uiState.selectedMcqAnswers }
                                    val correctCount = chapter.mcqs.count {
                                        uiState.selectedMcqAnswers[it.id] == it.correctIndex
                                    }
                                    Surface(
                                        modifier = Modifier.fillMaxWidth(),
                                        shape = MaterialTheme.shapes.medium,
                                        color = MaterialTheme.colorScheme.surfaceContainer,
                                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                                    ) {
                                        Row(
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .padding(horizontal = 14.dp, vertical = 10.dp),
                                            horizontalArrangement = Arrangement.SpaceBetween,
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Column {
                                                Text(
                                                    text = "Interactive Practice",
                                                    style = MaterialTheme.typography.titleSmall,
                                                    color = MaterialTheme.colorScheme.onSurface
                                                )
                                                Text(
                                                    text = "Score: $correctCount / ${chapter.mcqs.size} ($answeredCount answered)",
                                                    style = MaterialTheme.typography.bodySmall,
                                                    color = MaterialTheme.colorScheme.primary
                                                )
                                            }
                                            if (answeredCount > 0) {
                                                OutlinedButton(
                                                    onClick = { onResetMcqQuiz(chapter.mcqs.map { it.id }) },
                                                    modifier = Modifier.testTag("reset_mcq_btn")
                                                ) {
                                                    Icon(
                                                        imageVector = Icons.Outlined.Refresh,
                                                        contentDescription = null
                                                    )
                                                    Spacer(modifier = Modifier.width(6.dp))
                                                    Text("Reset")
                                                }
                                            }
                                        }
                                    }
                                }
                                itemsIndexed(chapter.mcqs, key = { _, m -> m.id }) { idx, mcq ->
                                    McqInteractiveCard(
                                        index = idx + 1,
                                        mcq = mcq,
                                        selectedOptionIndex = uiState.selectedMcqAnswers[mcq.id],
                                        isBookmarked = mcq.id in uiState.bookmarkedIds,
                                        onSelectOption = { opt -> onSelectMcqAnswer(mcq.id, opt) },
                                        onToggleBookmark = { onToggleBookmark(mcq.id) }
                                    )
                                }
                            }

                            ChapterTab.SHORT_QUESTIONS -> {
                                itemsIndexed(chapter.shortQuestions, key = { _, q -> q.id }) { idx, qa ->
                                    QuestionAnswerCard(
                                        index = idx + 1,
                                        item = qa,
                                        isBookmarked = qa.id in uiState.bookmarkedIds,
                                        onToggleBookmark = { onToggleBookmark(qa.id) }
                                    )
                                }
                            }

                            ChapterTab.LONG_QUESTIONS -> {
                                itemsIndexed(chapter.longQuestions, key = { _, q -> q.id }) { idx, qa ->
                                    QuestionAnswerCard(
                                        index = idx + 1,
                                        item = qa,
                                        isBookmarked = qa.id in uiState.bookmarkedIds,
                                        onToggleBookmark = { onToggleBookmark(qa.id) }
                                    )
                                }
                            }

                            ChapterTab.IMPORTANT -> {
                                val impMcqs = chapter.mcqs.filter { it.isImportant }
                                val impShort = chapter.shortQuestions.filter { it.isImportant }
                                val impLong = chapter.longQuestions.filter { it.isImportant }

                                item {
                                    BadgePill(
                                        text = "Board High-Yield Questions (${impMcqs.size + impShort.size + impLong.size})",
                                        containerColor = ImportantAmberContainer,
                                        contentColor = ImportantAmber
                                    )
                                }

                                itemsIndexed(impMcqs, key = { _, m -> "imp_${m.id}" }) { idx, mcq ->
                                    McqInteractiveCard(
                                        index = idx + 1,
                                        mcq = mcq,
                                        selectedOptionIndex = uiState.selectedMcqAnswers[mcq.id],
                                        isBookmarked = mcq.id in uiState.bookmarkedIds,
                                        onSelectOption = { opt -> onSelectMcqAnswer(mcq.id, opt) },
                                        onToggleBookmark = { onToggleBookmark(mcq.id) }
                                    )
                                }
                                itemsIndexed(impShort, key = { _, q -> "imp_${q.id}" }) { idx, qa ->
                                    QuestionAnswerCard(
                                        index = idx + 1,
                                        item = qa,
                                        isBookmarked = qa.id in uiState.bookmarkedIds,
                                        onToggleBookmark = { onToggleBookmark(qa.id) }
                                    )
                                }
                                itemsIndexed(impLong, key = { _, q -> "imp_${q.id}" }) { idx, qa ->
                                    QuestionAnswerCard(
                                        index = idx + 1,
                                        item = qa,
                                        isBookmarked = qa.id in uiState.bookmarkedIds,
                                        onToggleBookmark = { onToggleBookmark(qa.id) }
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun StudyNoteCard(note: StudyNote) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = note.heading,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = note.body,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
            note.keyPoint?.let { keyPoint ->
                Spacer(modifier = Modifier.height(10.dp))
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.7f)
                ) {
                    Row(
                        modifier = Modifier.padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.Lightbulb,
                            contentDescription = "Key formula or note",
                            tint = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            text = keyPoint,
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                    }
                }
            }
        }
    }
}
