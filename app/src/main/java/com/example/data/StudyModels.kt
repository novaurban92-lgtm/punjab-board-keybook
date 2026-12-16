package com.example.data

enum class BoardClass(val id: String, val title: String, val subtitle: String, val badge: String) {
    CLASS_9("9th", "9th Class", "Matric Part I", "SSC-I"),
    CLASS_10("10th", "10th Class", "Matric Part II", "SSC-II")
}

enum class SubjectIconType {
    MATH,
    PHYSICS,
    CHEMISTRY,
    BIOLOGY,
    ENGLISH,
    COMPUTER,
    PAK_STUDIES
}

enum class QuestionType(val label: String) {
    SHORT("Short Question"),
    LONG("Long Question")
}

data class StudyNote(
    val id: String,
    val heading: String,
    val body: String,
    val keyPoint: String? = null
)

data class SolvedExercise(
    val id: String,
    val exerciseTitle: String,
    val question: String,
    val steps: List<String>,
    val finalAnswer: String
)

data class McqItem(
    val id: String,
    val question: String,
    val options: List<String>,
    val correctIndex: Int,
    val explanation: String,
    val isImportant: Boolean = false,
    val pastPaperTag: String? = null
)

data class QuestionAnswer(
    val id: String,
    val type: QuestionType,
    val question: String,
    val answer: String,
    val isImportant: Boolean = false,
    val pastPaperTag: String? = null,
    val marks: Int = if (type == QuestionType.SHORT) 2 else 5
)

data class Chapter(
    val id: String,
    val subjectId: String,
    val number: Int,
    val title: String,
    val summary: String,
    val notes: List<StudyNote>,
    val solvedExercises: List<SolvedExercise>,
    val mcqs: List<McqItem>,
    val shortQuestions: List<QuestionAnswer>,
    val longQuestions: List<QuestionAnswer>
)

data class Subject(
    val id: String,
    val boardClass: BoardClass,
    val name: String,
    val code: String,
    val description: String,
    val iconType: SubjectIconType,
    val chapters: List<Chapter>
)

data class PastPaperSection(
    val title: String,
    val marksInfo: String,
    val questions: List<QuestionAnswer>
)

data class PastPaper(
    val id: String,
    val boardClass: BoardClass,
    val subjectId: String,
    val subjectName: String,
    val boardName: String,
    val year: Int,
    val sessionGroup: String,
    val totalMarks: Int,
    val objectiveMcqs: List<McqItem>,
    val subjectiveSections: List<PastPaperSection>
)

enum class StudyContentCategory(val label: String) {
    CHAPTER("Chapter"),
    MCQ("MCQ"),
    SHORT_QUESTION("Short Q"),
    LONG_QUESTION("Long Q"),
    SOLVED_EXERCISE("Exercise"),
    PAST_PAPER("Past Paper")
}

data class ImportantQuestionEntry(
    val id: String,
    val boardClass: BoardClass,
    val subjectId: String,
    val subjectName: String,
    val chapterId: String,
    val chapterTitle: String,
    val category: StudyContentCategory,
    val prompt: String,
    val answerPreview: String,
    val pastPaperTag: String?
)

data class SearchResultItem(
    val id: String,
    val category: StudyContentCategory,
    val boardClass: BoardClass,
    val subjectId: String,
    val subjectName: String,
    val chapterId: String? = null,
    val pastPaperId: String? = null,
    val title: String,
    val snippet: String,
    val isImportant: Boolean = false,
    val tag: String? = null
)

data class ResolvedBookmark(
    val bookmarkId: String,
    val category: StudyContentCategory,
    val boardClass: BoardClass,
    val subjectId: String,
    val subjectName: String,
    val chapterId: String? = null,
    val pastPaperId: String? = null,
    val title: String,
    val subtitle: String
)
