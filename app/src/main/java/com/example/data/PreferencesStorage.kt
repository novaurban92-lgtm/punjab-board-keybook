package com.example.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.keybookDataStore: DataStore<Preferences> by preferencesDataStore(
    name = "punjab_keybook_prefs"
)

class PreferencesStorage(private val context: Context) {

    private object Keys {
        val BOOKMARKED_IDS = stringSetPreferencesKey("bookmarked_ids")
        val COMPLETED_CHAPTER_IDS = stringSetPreferencesKey("completed_chapter_ids")
        val SELECTED_CLASS = stringPreferencesKey("selected_class")
    }

    val bookmarkedIds: Flow<Set<String>> = context.keybookDataStore.data.map { prefs ->
        prefs[Keys.BOOKMARKED_IDS] ?: emptySet()
    }

    val completedChapterIds: Flow<Set<String>> = context.keybookDataStore.data.map { prefs ->
        prefs[Keys.COMPLETED_CHAPTER_IDS] ?: emptySet()
    }

    val selectedClass: Flow<BoardClass> = context.keybookDataStore.data.map { prefs ->
        when (prefs[Keys.SELECTED_CLASS]) {
            BoardClass.CLASS_10.id -> BoardClass.CLASS_10
            else -> BoardClass.CLASS_9
        }
    }

    suspend fun toggleBookmark(itemId: String) {
        context.keybookDataStore.edit { prefs ->
            val current = prefs[Keys.BOOKMARKED_IDS] ?: emptySet()
            prefs[Keys.BOOKMARKED_IDS] = if (itemId in current) {
                current - itemId
            } else {
                current + itemId
            }
        }
    }

    suspend fun toggleChapterCompleted(chapterId: String) {
        context.keybookDataStore.edit { prefs ->
            val current = prefs[Keys.COMPLETED_CHAPTER_IDS] ?: emptySet()
            prefs[Keys.COMPLETED_CHAPTER_IDS] = if (chapterId in current) {
                current - chapterId
            } else {
                current + chapterId
            }
        }
    }

    suspend fun setSelectedClass(boardClass: BoardClass) {
        context.keybookDataStore.edit { prefs ->
            prefs[Keys.SELECTED_CLASS] = boardClass.id
        }
    }
}
