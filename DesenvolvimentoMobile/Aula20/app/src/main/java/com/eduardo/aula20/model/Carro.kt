package com.eduardo.aula20.model

import androidx.room.Entity

@Entity(tableName = Helper.TB_NAME)
data class Carro(
    val id: Int = 0,
    val modelo: String,
    val qtde: Int
)
