package com.eduardo.aula19.model

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update

@Dao
interface FilmeDAO {

    @Insert
    suspend fun inserir(filme: Filme)

    @Delete
    suspend fun deletar(filme: Filme)

    @Update
    suspend fun atualizar(filme: Filme)

    @Query("SELECT * FROM ${
        Helper.FILMES_TB}")
    suspend fun buscarTodos(): List<Filme>
}