package com.example.a3pag2pmdmadibideaviewmodel.views

import android.util.Log
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.lifecycle.ViewModel
import com.example.a3pag2pmdmadibideaviewmodel.models.Postrea

class PostreakViewModel : ViewModel() {

    private val _postreak = mutableStateListOf(
        Postrea(1, "Tarta de Queso", 5.0),
        Postrea(2, "Tiramisú", 6.0)
    )
    val postreak: List<Postrea> get() = _postreak

    fun gehituPostrea(izena: String, prezioa: Double) {
        val idBerria = (_postreak.maxOfOrNull { it.id } ?: 0) + 1
        Log.d ("View", _postreak.toString())
        _postreak.add(Postrea(idBerria, izena, prezioa))
    }
}