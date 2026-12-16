package com.example.data

object KeybookCatalog {
    fun getSubjectsForClass(boardClass: BoardClass): List<Subject> = when (boardClass) {
        BoardClass.CLASS_9 -> Class9Data.subjects
        BoardClass.CLASS_10 -> Class10Data.subjects
    }

    val allSubjects: List<Subject> by lazy {
        Class9Data.subjects + Class10Data.subjects
    }

    fun getSubjectById(subjectId: String): Subject? =
        allSubjects.firstOrNull { it.id == subjectId }

    fun getChapterById(chapterId: String): Pair<Subject, Chapter>? {
        for (subject in allSubjects) {
            val chapter = subject.chapters.firstOrNull { it.id == chapterId }
            if (chapter != null) return subject to chapter
        }
        return null
    }

    fun getPastPapersForClass(boardClass: BoardClass): List<PastPaper> =
        PastPapersData.papers.filter { it.boardClass == boardClass }

    fun getPastPaperById(paperId: String): PastPaper? =
        PastPapersData.papers.firstOrNull { it.id == paperId }

    fun getImportantQuestions(
        boardClass: BoardClass? = null,
        subjectId: String? = null
    ): List<ImportantQuestionEntry> {
        val entries = mutableListOf<ImportantQuestionEntry>()
        val targetSubjects = allSubjects.filter { subject ->
            (boardClass == null || subject.boardClass == boardClass) &&
                (subjectId == null || subject.id == subjectId)
        }
        for (subject in targetSubjects) {
            for (chapter in subject.chapters) {
                chapter.mcqs.filter { it.isImportant }.forEach { mcq ->
                    entries += ImportantQuestionEntry(
                        id = mcq.id,
                        boardClass = subject.boardClass,
                        subjectId = subject.id,
                        subjectName = subject.name,
                        chapterId = chapter.id,
                        chapterTitle = "Ch ${chapter.number}: ${chapter.title}",
                        category = StudyContentCategory.MCQ,
                        prompt = mcq.question,
                        answerPreview = "Ans: ${mcq.options[mcq.correctIndex]} — ${mcq.explanation}",
                        pastPaperTag = mcq.pastPaperTag
                    )
                }
                chapter.shortQuestions.filter { it.isImportant }.forEach { sq ->
                    entries += ImportantQuestionEntry(
                        id = sq.id,
                        boardClass = subject.boardClass,
                        subjectId = subject.id,
                        subjectName = subject.name,
                        chapterId = chapter.id,
                        chapterTitle = "Ch ${chapter.number}: ${chapter.title}",
                        category = StudyContentCategory.SHORT_QUESTION,
                        prompt = sq.question,
                        answerPreview = sq.answer,
                        pastPaperTag = sq.pastPaperTag
                    )
                }
                chapter.longQuestions.filter { it.isImportant }.forEach { lq ->
                    entries += ImportantQuestionEntry(
                        id = lq.id,
                        boardClass = subject.boardClass,
                        subjectId = subject.id,
                        subjectName = subject.name,
                        chapterId = chapter.id,
                        chapterTitle = "Ch ${chapter.number}: ${chapter.title}",
                        category = StudyContentCategory.LONG_QUESTION,
                        prompt = lq.question,
                        answerPreview = lq.answer,
                        pastPaperTag = lq.pastPaperTag
                    )
                }
            }
        }
        return entries
    }

    fun search(
        query: String,
        boardClassFilter: BoardClass? = null,
        categoryFilter: StudyContentCategory? = null
    ): List<SearchResultItem> {
        val trimmed = query.trim().lowercase()
        if (trimmed.isEmpty()) return emptyList()

        val results = mutableListOf<SearchResultItem>()
        val subjects = allSubjects.filter { boardClassFilter == null || it.boardClass == boardClassFilter }

        for (subject in subjects) {
            for (chapter in subject.chapters) {
                val chapterMatches = chapter.title.lowercase().contains(trimmed) ||
                    chapter.summary.lowercase().contains(trimmed) ||
                    subject.name.lowercase().contains(trimmed) ||
                    chapter.notes.any {
                        it.heading.lowercase().contains(trimmed) || it.body.lowercase().contains(trimmed)
                    }
                if (chapterMatches && (categoryFilter == null || categoryFilter == StudyContentCategory.CHAPTER)) {
                    results += SearchResultItem(
                        id = chapter.id,
                        category = StudyContentCategory.CHAPTER,
                        boardClass = subject.boardClass,
                        subjectId = subject.id,
                        subjectName = subject.name,
                        chapterId = chapter.id,
                        title = "Ch ${chapter.number}: ${chapter.title}",
                        snippet = chapter.summary
                    )
                }

                if (categoryFilter == null || categoryFilter == StudyContentCategory.SOLVED_EXERCISE) {
                    chapter.solvedExercises.filter {
                        it.question.lowercase().contains(trimmed) ||
                            it.finalAnswer.lowercase().contains(trimmed) ||
                            it.exerciseTitle.lowercase().contains(trimmed)
                    }.forEach { ex ->
                        results += SearchResultItem(
                            id = ex.id,
                            category = StudyContentCategory.SOLVED_EXERCISE,
                            boardClass = subject.boardClass,
                            subjectId = subject.id,
                            subjectName = subject.name,
                            chapterId = chapter.id,
                            title = "${ex.exerciseTitle} • ${subject.name}",
                            snippet = ex.question
                        )
                    }
                }

                if (categoryFilter == null || categoryFilter == StudyContentCategory.MCQ) {
                    chapter.mcqs.filter {
                        it.question.lowercase().contains(trimmed) ||
                            it.explanation.lowercase().contains(trimmed) ||
                            it.options.any { opt -> opt.lowercase().contains(trimmed) }
                    }.forEach { mcq ->
                        results += SearchResultItem(
                            id = mcq.id,
                            category = StudyContentCategory.MCQ,
                            boardClass = subject.boardClass,
                            subjectId = subject.id,
                            subjectName = subject.name,
                            chapterId = chapter.id,
                            title = mcq.question,
                            snippet = "Correct: ${mcq.options[mcq.correctIndex]}",
                            isImportant = mcq.isImportant,
                            tag = mcq.pastPaperTag
                        )
                    }
                }

                if (categoryFilter == null || categoryFilter == StudyContentCategory.SHORT_QUESTION) {
                    chapter.shortQuestions.filter {
                        it.question.lowercase().contains(trimmed) || it.answer.lowercase().contains(trimmed)
                    }.forEach { sq ->
                        results += SearchResultItem(
                            id = sq.id,
                            category = StudyContentCategory.SHORT_QUESTION,
                            boardClass = subject.boardClass,
                            subjectId = subject.id,
                            subjectName = subject.name,
                            chapterId = chapter.id,
                            title = sq.question,
                            snippet = sq.answer,
                            isImportant = sq.isImportant,
                            tag = sq.pastPaperTag
                        )
                    }
                }

                if (categoryFilter == null || categoryFilter == StudyContentCategory.LONG_QUESTION) {
                    chapter.longQuestions.filter {
                        it.question.lowercase().contains(trimmed) || it.answer.lowercase().contains(trimmed)
                    }.forEach { lq ->
                        results += SearchResultItem(
                            id = lq.id,
                            category = StudyContentCategory.LONG_QUESTION,
                            boardClass = subject.boardClass,
                            subjectId = subject.id,
                            subjectName = subject.name,
                            chapterId = chapter.id,
                            title = lq.question,
                            snippet = lq.answer,
                            isImportant = lq.isImportant,
                            tag = lq.pastPaperTag
                        )
                    }
                }
            }
        }

        if (categoryFilter == null || categoryFilter == StudyContentCategory.PAST_PAPER) {
            PastPapersData.papers
                .filter { boardClassFilter == null || it.boardClass == boardClassFilter }
                .filter {
                    it.subjectName.lowercase().contains(trimmed) ||
                        it.boardName.lowercase().contains(trimmed) ||
                        it.year.toString().contains(trimmed) ||
                        it.objectiveMcqs.any { m -> m.question.lowercase().contains(trimmed) } ||
                        it.subjectiveSections.any { s ->
                            s.questions.any { q -> q.question.lowercase().contains(trimmed) }
                        }
                }
                .forEach { pp ->
                    results += SearchResultItem(
                        id = pp.id,
                        category = StudyContentCategory.PAST_PAPER,
                        boardClass = pp.boardClass,
                        subjectId = pp.subjectId,
                        subjectName = pp.subjectName,
                        pastPaperId = pp.id,
                        title = "${pp.boardName} ${pp.year} • ${pp.subjectName}",
                        snippet = "${pp.boardClass.title} • ${pp.sessionGroup} (${pp.totalMarks} Marks)",
                        tag = "${pp.year}"
                    )
                }
        }

        return results
    }

    fun resolveBookmarks(bookmarkedIds: Set<String>): List<ResolvedBookmark> {
        if (bookmarkedIds.isEmpty()) return emptyList()
        val resolved = mutableListOf<ResolvedBookmark>()

        for (subject in allSubjects) {
            for (chapter in subject.chapters) {
                if (chapter.id in bookmarkedIds) {
                    resolved += ResolvedBookmark(
                        bookmarkId = chapter.id,
                        category = StudyContentCategory.CHAPTER,
                        boardClass = subject.boardClass,
                        subjectId = subject.id,
                        subjectName = subject.name,
                        chapterId = chapter.id,
                        title = "Ch ${chapter.number}: ${chapter.title}",
                        subtitle = "${subject.boardClass.title} • ${subject.name}"
                    )
                }
                chapter.solvedExercises.filter { it.id in bookmarkedIds }.forEach { ex ->
                    resolved += ResolvedBookmark(
                        bookmarkId = ex.id,
                        category = StudyContentCategory.SOLVED_EXERCISE,
                        boardClass = subject.boardClass,
                        subjectId = subject.id,
                        subjectName = subject.name,
                        chapterId = chapter.id,
                        title = ex.question,
                        subtitle = "${subject.boardClass.title} • ${subject.name} • ${ex.exerciseTitle}"
                    )
                }
                chapter.mcqs.filter { it.id in bookmarkedIds }.forEach { mcq ->
                    resolved += ResolvedBookmark(
                        bookmarkId = mcq.id,
                        category = StudyContentCategory.MCQ,
                        boardClass = subject.boardClass,
                        subjectId = subject.id,
                        subjectName = subject.name,
                        chapterId = chapter.id,
                        title = mcq.question,
                        subtitle = "Ans: ${mcq.options[mcq.correctIndex]} • ${subject.name} (${subject.boardClass.title})"
                    )
                }
                chapter.shortQuestions.filter { it.id in bookmarkedIds }.forEach { sq ->
                    resolved += ResolvedBookmark(
                        bookmarkId = sq.id,
                        category = StudyContentCategory.SHORT_QUESTION,
                        boardClass = subject.boardClass,
                        subjectId = subject.id,
                        subjectName = subject.name,
                        chapterId = chapter.id,
                        title = sq.question,
                        subtitle = "${subject.boardClass.title} • ${subject.name} • Ch ${chapter.number}"
                    )
                }
                chapter.longQuestions.filter { it.id in bookmarkedIds }.forEach { lq ->
                    resolved += ResolvedBookmark(
                        bookmarkId = lq.id,
                        category = StudyContentCategory.LONG_QUESTION,
                        boardClass = subject.boardClass,
                        subjectId = subject.id,
                        subjectName = subject.name,
                        chapterId = chapter.id,
                        title = lq.question,
                        subtitle = "${subject.boardClass.title} • ${subject.name} • Ch ${chapter.number}"
                    )
                }
            }
        }

        PastPapersData.papers.filter { it.id in bookmarkedIds }.forEach { pp ->
            resolved += ResolvedBookmark(
                bookmarkId = pp.id,
                category = StudyContentCategory.PAST_PAPER,
                boardClass = pp.boardClass,
                subjectId = pp.subjectId,
                subjectName = pp.subjectName,
                pastPaperId = pp.id,
                title = "${pp.boardName} ${pp.year} — ${pp.subjectName}",
                subtitle = "${pp.boardClass.title} • ${pp.sessionGroup}"
            )
        }

        return resolved
    }
}
