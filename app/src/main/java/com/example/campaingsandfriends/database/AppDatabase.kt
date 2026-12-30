package com.example.campaingsandfriends.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.campaingsandfriends.dao.CampaniaDao
import com.example.campaingsandfriends.dao.ObjetoDao
import com.example.campaingsandfriends.dao.PersonajeDao
import com.example.campaingsandfriends.dao.PersonajeObjetoDao
import com.example.campaingsandfriends.model.CampaniaGuardable
import com.example.campaingsandfriends.model.ObjetoGuardable
import com.example.campaingsandfriends.model.PersonajeGuardable
import com.example.campaingsandfriends.model.PersonajeObjetoCrossRef

@Database(
    entities = [
        PersonajeGuardable::class,
        CampaniaGuardable::class,
        ObjetoGuardable::class,
        PersonajeObjetoCrossRef::class
    ],
    version = 3,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun personajeDao(): PersonajeDao
    abstract fun campaniaDao(): CampaniaDao
    abstract fun objetoDao(): ObjetoDao
    abstract fun personajeObjetoDao(): PersonajeObjetoDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "campaigns_and_friends_db"
                )
                    .fallbackToDestructiveMigration(dropAllTables = true)
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
