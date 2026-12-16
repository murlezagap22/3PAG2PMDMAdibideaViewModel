package com.example.a3pag2pmdmadibideaviewmodel.views

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import com.example.a3pag2pmdmadibideaviewmodel.models.Postrea

class PostreakViewModel : ViewModel() {

    // 1. Carga inicial de datos
    private val _postreak = mutableStateListOf(
        Postrea(1, "Tarta de Queso", 5),
        Postrea(2, "Tiramisú", 6)
    )

    // 2. Mostrar los datos
    val postreak: List<Postrea> get() = _postreak

    // 3. Añadir postres
    fun gehituPostrea(izena: String, prezioa: Int) {
        val idBerria = (_postreak.maxOfOrNull { it.id } ?: 0) + 1
        _postreak.add(Postrea(idBerria, izena, prezioa))
    }
}