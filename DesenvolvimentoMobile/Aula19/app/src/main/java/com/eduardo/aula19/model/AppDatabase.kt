package com.eduardo.aula19.model

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [Filme::class], version = 1)
abstract class AppDatabase : RoomDatabase() {


    abstract fun filmeDao(): FilmeDAO

    companion object { // similar a criar variaveis e metodos estaticos em Java

        private var INSTANCE : AppDatabase?= null

        fun getInstance(context: Context) : AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context = context,
                    klass = AppDatabase::class.java,
                    name = Helper.DB_NAME
                ).build()
                INSTANCE = instance
                instance
            }
        }


    }
}