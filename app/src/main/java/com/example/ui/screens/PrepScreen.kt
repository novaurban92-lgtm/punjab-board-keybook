package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.Description
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Surface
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.BoardClass
import com.example.data.ImportantQuestionEntry
import com.example.data.KeybookCatalog
import com.example.data.PastPaper
import com.example.ui.KeybookUiState
import com.example.ui.components.BadgePill
import com.example.ui.components.BoardClassSwitcher
import com.example.ui.components.BookmarkToggleButton
import com.example.ui.components.EmptyStateIllustration
import com.example.ui.components.McqInteractiveCard
import com.example.ui.components.QuestionAnswerCard
import com.example.ui.theme.ImportantAmber
import com.example.ui.theme.ImportantAmberContainer

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PrepScreen(
    uiState: KeybookUiState,
    initialMode: Int = 0,
    onSelectClass: (BoardClass) -> Unit,
    onSelectSubjectFilter: (String?) -> Unit,
    onToggleBookmark: (String) -> Unit,
    onOpenChapter: (String) -> Unit,
    onOpenPastPaper: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var mode by rememberSaveable(initialMode) { mutableIntStateOf(initialMode) }
    val subjects = KeybookCatalog.getSubjectsForClass(uiState.prepClassFilter)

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
                text = "Board Exam Prep",
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.onBackground
            )
            Spacer(modifier = Modifier.height(10.dp))

            SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
                SegmentedButton(
                    selected = mode == 0,
                    onClick = { mode = 0 },
                    shape = SegmentedButtonDefaults.itemShape(index = 0, count = 2),
                    modifier = Modifier.testTag("prep_tab_important")
                ) {
                    Text("Important Questions")
                }
                SegmentedButton(
                    selected = mode == 1,
                    onClick = { mode = 1 },
                    shape = SegmentedButtonDefaults.itemShape(index = 1, count = 2),
                    modifier = Modifier.testTag("prep_tab_past_papers")
                ) {
                    Text("Past Papers")
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            BoardClassSwitcher(
                selectedClass = uiState.prepClassFilter,
                onSelectClass = onSelectClass
            )

            Spacer(modifier = Modifier.height(8.dp))

            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                contentPadding = PaddingValues(vertical = 4.dp)
            ) {
                item {
                    FilterChip(
                        selected = uiState.prepSubjectFilterId == null,
                        onClick = { onSelectSubjectFilter(null) },
                        label = { Text("All Subjects") }
                    )
                }
                items(subjects, key = { it.id }) { subject ->
                    FilterChip(
                        selected = uiState.prepSubjectFilterId == subject.id,
                        onClick = {
                            onSelectSubjectFilter(
                                if (uiState.prepSubjectFilterId == subject.id) null else subject.id
                            )
                        },
                        label = { Text(subject.name) }
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            if (mode == 0) {
                val importantList = uiState.importantQuestionsForPrep
                if (importantList.isEmpty()) {
                    EmptyStateIllustration(
                        title = "No Important Questions Found",
                        subtitle = "Try selecting All Subjects or switch between 9th and 10th Class."
                    )
                } else {
                    LazyColumn(
                        contentPadding = PaddingValues(bottom = 20.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp),
                        modifier = Modifier.fillMaxSize()
                    ) {
                        items(importantList, key = { it.id }) { entry ->
                            ImportantQuestionCard(
                                entry = entry,
                                isBookmarked = entry.id in uiState.bookmarkedIds,
                                onToggleBookmark = { onToggleBookmark(entry.id) },
                                onOpenChapter = { onOpenChapter(entry.chapterId) }
                            )
                        }
                    }
                }
            } else {
                val papers = uiState.pastPapersForPrep
                if (papers.isEmpty()) {
                    EmptyStateIllustration(
                        title = "No Past Papers for This Filter",
                        subtitle = "Select All Subjects to browse solved BISE Lahore, Rawalpindi, and Multan papers."
                    )
                } else {
                    LazyColumn(
                        contentPadding = PaddingValues(bottom = 20.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp),
                        modifier = Modifier.fillMaxSize()
                    ) {
                        items(papers, key = { it.id }) { paper ->
                            PastPaperCard(
                                paper = paper,
                                isBookmarked = paper.id in uiState.bookmarkedIds,
                                onOpen = { onOpenPastPaper(paper.id) },
                                onToggleBookmark = { onToggleBookmark(paper.id) }
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ImportantQuestionCard(
    entry: ImportantQuestionEntry,
    isBookmarked: Boolean,
    onToggleBookmark: () -> Unit,
    onOpenChapter: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clip(MaterialTheme.shapes.medium)
            .clickable(onClick = onOpenChapter),
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    modifier = Modifier.weight(1f),
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    BadgePill(
                        text = entry.category.label,
                        containerColor = ImportantAmberContainer,
                        contentColor = ImportantAmber,
                        icon = Icons.Filled.Star
                    )
                    BadgePill(text = entry.subjectName)
                    entry.pastPaperTag?.let { tag ->
                        BadgePill(
                            text = tag,
                            containerColor = MaterialTheme.colorScheme.secondaryContainer,
                            contentColor = MaterialTheme.colorScheme.onSecondaryContainer
                        )
                    }
                }
                BookmarkToggleButton(
                    isBookmarked = isBookmarked,
                    onToggle = onToggleBookmark,
                    contentDescription = if (isBookmarked) "Remove bookmark" else "Bookmark question"
                )
            }
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = entry.prompt,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = entry.answerPreview,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "${entry.boardClass.title} • ${entry.chapterTitle}",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.primary
            )
        }
    }
}

@Composable
private fun PastPaperCard(
    paper: PastPaper,
    isBookmarked: Boolean,
    onOpen: () -> Unit,
    onToggleBookmark: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("past_paper_card_${paper.id}")
            .clip(MaterialTheme.shapes.medium)
            .clickable(onClick = onOpen),
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                shape = MaterialTheme.shapes.small,
                color = MaterialTheme.colorScheme.primaryContainer
            ) {
                Icon(
                    imageVector = Icons.Outlined.Description,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.padding(12.dp)
                )
            }
            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(horizontal = 14.dp)
            ) {
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    BadgePill(text = "${paper.year}")
                    BadgePill(
                        text = paper.boardName,
                        containerColor = MaterialTheme.colorScheme.secondaryContainer,
                        contentColor = MaterialTheme.colorScheme.onSecondaryContainer
                    )
                }
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = "${paper.boardClass.title} ${paper.subjectName}",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "${paper.sessionGroup} • ${paper.totalMarks} Marks • Solved",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            BookmarkToggleButton(
                isBookmarked = isBookmarked,
                onToggle = onToggleBookmark,
                contentDescription = if (isBookmarked) "Remove paper bookmark" else "Bookmark past paper"
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PastPaperDetailScreen(
    paperId: String,
    uiState: KeybookUiState,
    onBack: () -> Unit,
    onToggleBookmark: (String) -> Unit,
    onSelectMcqAnswer: (String, Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val paper = KeybookCatalog.getPastPaperById(paperId)

    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = paper?.let { "${it.boardName} ${it.year}" } ?: "Past Paper",
                            style = MaterialTheme.typography.titleLarge
                        )
                        if (paper != null) {
                            Text(
                                text = "${paper.boardClass.title} • ${paper.subjectName}",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("paper_back_btn")) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Outlined.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                },
                actions = {
                    if (paper != null) {
                        BookmarkToggleButton(
                            isBookmarked = paper.id in uiState.bookmarkedIds,
                            onToggle = { onToggleBookmark(paper.id) },
                            contentDescription = "Bookmark past paper"
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surface
                )
            )
        }
    ) { innerPadding ->
        if (paper == null) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                contentAlignment = Alignment.Center
            ) {
                Text("Past paper not found.")
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                item {
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = MaterialTheme.shapes.medium,
                        color = MaterialTheme.colorScheme.primary
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(
                                text = "${paper.boardName} — ${paper.sessionGroup}",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.88f)
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "${paper.boardClass.title} ${paper.subjectName} (${paper.year})",
                                style = MaterialTheme.typography.titleLarge,
                                color = MaterialTheme.colorScheme.onPrimary
                            )
                            Text(
                                text = "Total Marks: ${paper.totalMarks} • Objective & Subjective Solved",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.9f)
                            )
                        }
                    }
                }

                item {
                    Text(
                        text = "Objective Type (MCQs)",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.primary
                    )
                }

                itemsIndexed(paper.objectiveMcqs, key = { _, m -> m.id }) { idx, mcq ->
                    McqInteractiveCard(
                        index = idx + 1,
                        mcq = mcq,
                        selectedOptionIndex = uiState.selectedMcqAnswers[mcq.id],
                        isBookmarked = mcq.id in uiState.bookmarkedIds,
                        onSelectOption = { opt -> onSelectMcqAnswer(mcq.id, opt) },
                        onToggleBookmark = { onToggleBookmark(mcq.id) }
                    )
                }

                paper.subjectiveSections.forEach { section ->
                    item {
                        Spacer(modifier = Modifier.height(4.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = section.title,
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Text(
                                text = section.marksInfo,
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                    itemsIndexed(section.questions, key = { _, q -> q.id }) { idx, qa ->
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
