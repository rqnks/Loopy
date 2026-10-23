package com.loopy.app.data.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [UserEntity::class, AuthEventEntity::class],
    version = 1,
    exportSchema = false
)
abstract class LoopyDatabase : RoomDatabase() {

    abstract fun userDao(): UserDao
    abstract fun authEventDao(): AuthEventDao

    companion object {
        @Volatile
        private var instance: LoopyDatabase? = null

        fun get(context: Context): LoopyDatabase =
            instance ?: synchronized(this) {
                instance ?: Room.databaseBuilder(
                    context.applicationContext,
                    LoopyDatabase::class.java,
                    "loopy.db"
                ).build().also { instance = it }
            }
    }
}
