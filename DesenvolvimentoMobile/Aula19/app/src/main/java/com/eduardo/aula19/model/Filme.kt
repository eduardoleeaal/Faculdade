package com.eduardo.aula19.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "filmes")
data class Filme(
    @PrimaryKey(autoGenerate = true)
    var id: Int = 0,
    val titulo: String,
    val diretor: String
)
