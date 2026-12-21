package com.eduardo.atividade04.viewmodel

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.eduardo.atividade04.model.Produto

class ProdutoViewModel : ViewModel() {
    var listaProdutos = mutableStateOf(listOf<Produto>())
        private set

    fun adicionarProduto(produto: Produto) {
        listaProdutos.value = listaProdutos.value + produto
    }
    fun deletarProduto(id: Int) {
        listaProdutos.value = listaProdutos.value.filter { it.id != id }
    }
}