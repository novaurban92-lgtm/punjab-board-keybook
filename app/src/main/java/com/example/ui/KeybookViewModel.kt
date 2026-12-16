package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.BoardClass
import com.example.data.ImportantQuestionEntry
import com.example.data.KeybookCatalog
import com.example.data.PastPaper
import com.example.data.PreferencesStorage
import com.example.data.ResolvedBookmark
import com.example.data.SearchResultItem
import com.example.data.StudyContentCategory
import com.example.data.Subject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class KeybookUiState(
    val selectedClass: BoardClass = BoardClass.CLASS_9,
    val bookmarkedIds: Set<String> = emptySet(),
    val completedChapterIds: Set<String> = emptySet(),
    val searchQuery: String = "",
    val searchClassFilter: BoardClass? = null,
    val searchCategoryFilter: StudyContentCategory? = null,
    val prepClassFilter: BoardClass = BoardClass.CLASS_9,
    val prepSubjectFilterId: String? = null,
    val selectedMcqAnswers: Map<String, Int> = emptyMap()
) {
    val subjectsForSelectedClass: List<Subject>
        get() = KeybookCatalog.getSubjectsForClass(selectedClass)

    val resolvedBookmarks: List<ResolvedBookmark>
        get() = KeybookCatalog.resolveBookmarks(bookmarkedIds)

    val searchResults: List<SearchResultItem>
        get() = KeybookCatalog.search(
            query = searchQuery,
            boardClassFilter = searchClassFilter,
            categoryFilter = searchCategoryFilter
        )

    val importantQuestionsForPrep: List<ImportantQuestionEntry>
        get() = KeybookCatalog.getImportantQuestions(
            boardClass = prepClassFilter,
            subjectId = prepSubjectFilterId
        )

    val pastPapersForPrep: List<PastPaper>
        get() = KeybookCatalog.getPastPapersForClass(prepClassFilter).let { papers ->
            if (prepSubjectFilterId == null) papers
            else papers.filter { it.subjectId == prepSubjectFilterId }
        }
}

private data class LocalTransientState(
    val searchQuery: String = "",
    val searchClassFilter: BoardClass? = null,
    val searchCategoryFilter: StudyContentCategory? = null,
    val prepClassFilter: BoardClass? = null,
    val prepSubjectFilterId: String? = null,
    val selectedMcqAnswers: Map<String, Int> = emptyMap()
)

class KeybookViewModel(application: Application) : AndroidViewModel(application) {

    private val storage = PreferencesStorage(application.applicationContext)
    private val transientState = MutableStateFlow(LocalTransientState())

    val uiState: StateFlow<KeybookUiState> = combine(
        storage.selectedClass,
        storage.bookmarkedIds,
        storage.completedChapterIds,
        transientState
    ) { selectedClass, bookmarks, completedChapters, transient ->
        KeybookUiState(
            selectedClass = selectedClass,
            bookmarkedIds = bookmarks,
            completedChapterIds = completedChapters,
            searchQuery = transient.searchQuery,
            searchClassFilter = transient.searchClassFilter,
            searchCategoryFilter = transient.searchCategoryFilter,
            prepClassFilter = transient.prepClassFilter ?: selectedClass,
            prepSubjectFilterId = transient.prepSubjectFilterId,
            selectedMcqAnswers = transient.selectedMcqAnswers
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = KeybookUiState()
    )

    fun selectClass(boardClass: BoardClass) {
        viewModelScope.launch {
            storage.setSelectedClass(boardClass)
        }
        transientState.update {
            it.copy(prepClassFilter = boardClass, prepSubjectFilterId = null)
        }
    }

    fun toggleBookmark(itemId: String) {
        viewModelScope.launch {
            storage.toggleBookmark(itemId)
        }
    }

    fun toggleChapterCompleted(chapterId: String) {
        viewModelScope.launch {
            storage.toggleChapterCompleted(chapterId)
        }
    }

    fun updateSearchQuery(query: String) {
        transientState.update { it.copy(searchQuery = query) }
    }

    fun setSearchClassFilter(boardClass: BoardClass?) {
        transientState.update { it.copy(searchClassFilter = boardClass) }
    }

    fun setSearchCategoryFilter(category: StudyContentCategory?) {
        transientState.update { it.copy(searchCategoryFilter = category) }
    }

    fun setPrepClassFilter(boardClass: BoardClass) {
        transientState.update {
            it.copy(prepClassFilter = boardClass, prepSubjectFilterId = null)
        }
    }

    fun setPrepSubjectFilter(subjectId: String?) {
        transientState.update { it.copy(prepSubjectFilterId = subjectId) }
    }

    fun selectMcqAnswer(mcqId: String, optionIndex: Int) {
        transientState.update { state ->
            state.copy(selectedMcqAnswers = state.selectedMcqAnswers + (mcqId to optionIndex))
        }
    }

    fun resetMcqQuiz(mcqIds: List<String>) {
        transientState.update { state ->
            state.copy(selectedMcqAnswers = state.selectedMcqAnswers - mcqIds.toSet())
        }
    }
}
