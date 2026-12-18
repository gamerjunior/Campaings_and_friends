package com.example.campaingsandfriends.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.campaingsandfriends.dao.PersonajeDao
import com.example.campaingsandfriends.model.CampaniaGuardable
import com.example.campaingsandfriends.model.PersonajeGuardable

/**
 * Base de datos Room principal de la aplicación.
 */
@Database(
    entities = [PersonajeGuardable::class, CampaniaGuardable::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun personajeDao(): PersonajeDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "campaigns_and_friends_db"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}
