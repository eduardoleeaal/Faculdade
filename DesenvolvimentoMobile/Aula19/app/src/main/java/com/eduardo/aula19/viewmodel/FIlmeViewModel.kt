package com.eduardo.aula19.viewmodel

import android.content.Context
import android.util.Log
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.eduardo.aula19.model.AppDatabase
import com.eduardo.aula19.model.Filme
import kotlinx.coroutines.launch

class FilmeViewModel(context: Context) : ViewModel() {

    var filmeDB = AppDatabase.getInstance(context)
    var filmeDao = filmeDB.filmeDao()
    var listaFilmes = mutableStateOf(listOf<Filme>())
        private set

    init {
        carregarFilmes()
    }

    private fun carregarFilmes(){

        viewModelScope.launch {
            listaFilmes.value = filmeDao.buscarTodos()
        }
    }

    fun salvarFilme(titulo: String, diretor: String): String {

        titulo.trim()
        diretor.trim()

        if (titulo.isBlank() || diretor.isBlank()) {
            return "Preencha todos os campos corretamente."
        } else {

            val filme = Filme(titulo = titulo, diretor = diretor)
            var msg = ""
            viewModelScope.launch {
                msg = try {
                    filmeDao.inserir(filme)
                    carregarFilmes() // atualizamos a lista de filmes
                    "Filme adicionado a lista"
                } catch (e: Exception) {
                    Log.e("ERRO DB", "Erro ao salvar filme: ${e.message}")
                    "Erro ao adicionar filme a lista"
                }
            }
            return msg
        }
    }

    fun deletarFilme(filme: Filme) : String {
        var msg = ""
        viewModelScope.launch {

            msg = try {

                filmeDao.deletar(filme)
                carregarFilmes()
                "Filme deletado com sucesso"
            } catch (e: Exception) {
                Log.e("ERRO DB", "Erro ao deletar filme: ${e.message}")
                "Erro ao deletar filme"
            }
        }
        return msg
    }


    fun editarFilme(id: Int, titulo: String, diretor: String) : String {


        var msg = ""

        viewModelScope.launch {

            msg = try {
                filmeDao.atualizar(Filme(id, titulo, diretor))
                carregarFilmes()
                "Filme editado com sucesso"
            } catch (e: Exception){
                Log.e("ERRO DB", "Erro ao atualizar filme: ${e.message}")
                "Falha ao editar"
            }
        }
        return msg
    }

}