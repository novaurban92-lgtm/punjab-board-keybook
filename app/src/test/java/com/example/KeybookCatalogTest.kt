package com.example

import com.example.data.BoardClass
import com.example.data.KeybookCatalog
import com.example.data.StudyContentCategory
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class KeybookCatalogTest {

    @Test
    fun separateSubjectListsExistFor9thAnd10thClass() {
        val subjects9 = KeybookCatalog.getSubjectsForClass(BoardClass.CLASS_9)
        val subjects10 = KeybookCatalog.getSubjectsForClass(BoardClass.CLASS_10)

        assertTrue(subjects9.size >= 7)
        assertTrue(subjects10.size >= 7)
        assertTrue(subjects9.all { it.boardClass == BoardClass.CLASS_9 })
        assertTrue(subjects10.all { it.boardClass == BoardClass.CLASS_10 })
        assertTrue(subjects9.map { it.id }.intersect(subjects10.map { it.id }.toSet()).isEmpty())
    }

    @Test
    fun everyChapterHasStudyMaterialQuestionsAndSolvedExercises() {
        KeybookCatalog.allSubjects.forEach { subject ->
            assertFalse("Subject ${subject.id} should have chapters", subject.chapters.isEmpty())
            subject.chapters.forEach { chapter ->
                assertFalse("${chapter.id} missing notes", chapter.notes.isEmpty())
                assertFalse("${chapter.id} missing solved exercises", chapter.solvedExercises.isEmpty())
                assertFalse("${chapter.id} missing mcqs", chapter.mcqs.isEmpty())
                assertFalse("${chapter.id} missing short questions", chapter.shortQuestions.isEmpty())
                assertFalse("${chapter.id} missing long questions", chapter.longQuestions.isEmpty())
            }
        }
    }

    @Test
    fun searchFindsResultsAcrossClassesAndCategories() {
        val quadraticResults = KeybookCatalog.search("Quadratic", BoardClass.CLASS_10)
        assertTrue(quadraticResults.isNotEmpty())
        assertTrue(quadraticResults.all { it.boardClass == BoardClass.CLASS_10 })

        val pastPaperResults = KeybookCatalog.search("2024", null, StudyContentCategory.PAST_PAPER)
        assertTrue(pastPaperResults.isNotEmpty())
    }

    @Test
    fun bookmarksAndImportantQuestionsResolveProperly() {
        val important = KeybookCatalog.getImportantQuestions(BoardClass.CLASS_9)
        assertTrue(important.isNotEmpty())

        val resolved = KeybookCatalog.resolveBookmarks(
            setOf("c9_math_ch1", "c10_math_ch1_mcq1", "pp_9_math_lhr_2024")
        )
        assertEquals(3, resolved.size)
        assertNotNull(KeybookCatalog.getChapterById("c9_math_ch1"))
    }
}
