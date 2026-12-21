package com.eduardo.aula19.view

import android.annotation.SuppressLint
import android.content.Context
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Divider
import androidx.compose.material3.DividerDefaults
import androidx.compose.material3.HorizontalDivider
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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.eduardo.aula19.model.Filme
import com.eduardo.aula19.viewmodel.FilmeViewModel

class MainActivity : ComponentActivity() {
    @SuppressLint("ViewModelConstructorInComposable")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val context = LocalContext.current
            val filmeVM = FilmeViewModel(context)
            TelaInicial(filmeVM, context)
        }
    }
}


@Composable
fun TelaInicial(filmeVM: FilmeViewModel, context: Context) {

    var listaFilmes by filmeVM.listaFilmes
    var titulo by remember { mutableStateOf("") }
    var diretor by remember { mutableStateOf("") }
    var txtBtn by remember { mutableStateOf("Cadastrar") }
    var modoEditar by remember { mutableStateOf(false) }
    var idEditar by remember { mutableStateOf(0) }
    val focus = LocalFocusManager.current



    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(15.dp)
    ) {
        Text(
            text = "Cadastro de Filmes",
            Modifier
                .fillMaxWidth()
                .padding(vertical = 5.dp),
            textAlign = TextAlign.Center,
            fontSize = 20.sp
        )

        OutlinedTextField(
            value = titulo,
            onValueChange = { titulo = it },
            label = { Text("Titulo") },
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 5.dp)
        )

        OutlinedTextField(
            value = diretor,
            onValueChange = { diretor = it },
            label = { Text("Diretor") },
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 5.dp)
        )

        Button(



            modifier = Modifier
                .fillMaxWidth(),
            onClick = {
                if (modoEditar) {
                    var filmeEditado = filmeVM.editarFilme(idEditar, titulo, diretor)
                    Toast.makeText(context, filmeEditado, Toast.LENGTH_SHORT).show()
                    modoEditar = false
                    txtBtn = "Cadastrar"
                    idEditar = 0
                    titulo = ""
                    diretor = ""
                    focus.clearFocus()
                    return@Button
                }

                val msg = filmeVM.salvarFilme(titulo, diretor)
                Toast.makeText(context, msg, Toast.LENGTH_SHORT).show()

                titulo = ""
                diretor = ""
                focus.clearFocus()

            },
            enabled = titulo.isNotBlank() && diretor.isEmpty()) {
            Text(txtBtn)
        }

        HorizontalDivider(
            Modifier.padding(vertical = 5.dp),
            DividerDefaults.Thickness,
            DividerDefaults.color
        )

        Text(
            text = "Filmes Cadastrados",
            Modifier
                .fillMaxWidth()
                .padding(vertical = 5.dp),
            textAlign = TextAlign.Center,
            fontSize = 18.sp
        )

        LazyColumn {

            items(listaFilmes) {

                filmeAtual ->
                    Text("${filmeAtual.titulo} (${filmeAtual.diretor})",
                        fontSize = 18.sp,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 5.dp))

                Row(modifier = Modifier.fillMaxWidth()) {
                    Button(onClick = {

                        modoEditar = true
                        txtBtn = "Atualizar"
                        titulo = filmeAtual.titulo
                        diretor = filmeAtual.diretor


                    }) {
                        Text("Editar")
                    }
                    Button(onClick = {

                        val msg = filmeVM.deletarFilme(filmeAtual)
                        Toast.makeText(context, msg, Toast.LENGTH_SHORT).show()

                    }) {
                        Text("Apagar")
                    }
                }

            }

        }


    }

}