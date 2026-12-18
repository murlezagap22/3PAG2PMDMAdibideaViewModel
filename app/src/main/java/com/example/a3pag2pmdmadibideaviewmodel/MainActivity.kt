package com.example.a3pag2pmdmadibideaviewmodel

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableDoubleStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.a3pag2pmdmadibideaviewmodel.models.Postrea
import com.example.a3pag2pmdmadibideaviewmodel.ui.theme._3PAG2PMDMAdibideaViewModelTheme
import com.example.a3pag2pmdmadibideaviewmodel.views.PostreakViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            _3PAG2PMDMAdibideaViewModelTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    PostreakAPP(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun PostreakAPP(modifier: Modifier = Modifier,
                postreakVM: PostreakViewModel = viewModel())
{
    Column {
        PostreakForm(
            gehituPostrea = { izena, prezioa ->
                postreakVM.gehituPostrea(izena, prezioa)
            }
        )

        showPostreak(postreakVM.postreak)
    }
}

@Composable
fun PostreakForm(gehituPostrea: (String, Double) -> Unit) {
    var izena by rememberSaveable { mutableStateOf("") }
    var prezioa by rememberSaveable { mutableStateOf("") }

    Card(modifier = Modifier.fillMaxWidth()){
        TextField(
            value = izena,
            onValueChange = {izena = it},
            label = {Text(text = "izena")}
        )

        TextField(
            value = prezioa,
            onValueChange = {prezioa = it},
            label = {Text(text = "prezioa")}
        )

        Button(
            onClick = {
                val prezioDouble = prezioa.toDoubleOrNull() ?: 0.0
                gehituPostrea(izena, prezioDouble)
            }
        ) {
            Text(text = "Gehitu")
        }
    }
}

@Composable
fun showPostreak(postreak: List<Postrea>) {

    LazyColumn {
        items(postreak, key = { it.id }) { postre ->

            Card {
                Column {
                    Text(text = "Izena: ${postre.izena}")
                    Text(text = "Prezioa: ${postre.prezioa} €")
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    _3PAG2PMDMAdibideaViewModelTheme {
        PostreakAPP()
    }
}