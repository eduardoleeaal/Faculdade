package com.eduardo.atividade04.view

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.eduardo.atividade04.viewmodel.ProdutoViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import com.eduardo.atividade04.model.Produto


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TelaPrincipal()
        }
    }
}

@Composable
fun TelaPrincipal(){
    val produtoViewModel: ProdutoViewModel = viewModel()
    val listaProdutos by produtoViewModel.listaProdutos
    val context = LocalContext.current
    val foco = LocalFocusManager.current

    var nome by remember { mutableStateOf("") }
    var preco by remember { mutableStateOf("") }
    var categoria by remember { mutableStateOf("") }

    Column (
        Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            "Cadastro de Produtos",
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.Center,
            fontSize = 25.sp)

        OutlinedTextField(value = nome,
            onValueChange = { nome = it },
            label = { Text(text = "Nome") },
            modifier = Modifier.fillMaxWidth().padding(vertical = 3.dp)
        )
        OutlinedTextField(value = preco,
            onValueChange = { preco = it },
            label = { Text(text = "Preço") },
            modifier = Modifier.fillMaxWidth().padding(vertical = 3.dp),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
        )
        OutlinedTextField(value = categoria,
            onValueChange = { categoria = it },
            label = { Text(text = "Categoria") },
            modifier = Modifier.fillMaxWidth().padding(vertical = 3.dp)
        )

        Button(
            onClick = {
                if (nome.isBlank() || preco.isBlank() || categoria.isBlank()) {
                    // Exibir mensagem de erro
                    Toast.makeText(context, "Por favor, preencha todos os campos.", Toast.LENGTH_SHORT).show()
                    return@Button
                }

                if (preco.toDouble() <= 0.0) {
                    Toast.makeText(context, "O preço não pode ser menor ou igual a zero.", Toast.LENGTH_SHORT).show()
                    return@Button
                }

                val produto = Produto(
                    id = (listaProdutos.maxOfOrNull { it.id } ?: 0) + 1,
                    nome = nome,
                    preco = preco.toDoubleOrNull() ?: 0.0,
                    categoria = categoria
                )

                produtoViewModel.adicionarProduto(produto)

                nome = ""
                preco = ""
                categoria = ""
                foco.clearFocus()

                Toast.makeText(context, "Produto adicionado com sucesso!", Toast.LENGTH_SHORT).show()
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 10.dp),
            enabled = nome.isNotBlank() && preco.isNotBlank() && categoria.isNotBlank()
        ) {
            Text(text = "Adicionar Produto")
        }

        Text(
            "Lista de Produtos",
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 15.dp),
            textAlign = TextAlign.Center,
            fontSize = 20.sp
        )

        LazyColumn {
            items(listaProdutos) {

                produtoAtual ->

                Column (
                    Modifier
                        .fillMaxWidth()
                        .padding(10.dp)
                        .combinedClickable(
                            onClick={},
                            onLongClick = {
                                produtoViewModel.deletarProduto(produtoAtual.id)
                            }
                        )
                ){
                    Text(
                        text = "(Id # ${produtoAtual.id}) " +
                                "${produtoAtual.nome} - " +
                                "R$ ${"%.2f".format(produtoAtual.preco)} - " +
                                produtoAtual.categoria,
                        fontSize = 18.sp
                    )
                }
            }
        }
    }
}