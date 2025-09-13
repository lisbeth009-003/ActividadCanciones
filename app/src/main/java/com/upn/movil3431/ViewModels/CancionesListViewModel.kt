package com.upn.movil3431.ViewModels

import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.google.firebase.Firebase
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.ValueEventListener
import com.google.firebase.database.database
import com.upn.movil3431.entities.Cancion

class CancionesListViewModel: ViewModel() {
    val canciones = mutableStateListOf<Cancion>()
    var isLoading by mutableStateOf(value = false)

    private val database = Firebase.database
    private val myRef = database.getReference("canciones")

    fun loadCanciones() {
        isLoading= true
        myRef.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                canciones.clear() // limpiar antes de volver a llenar
                for (item in snapshot.children) {
                    val cancion = item.getValue(Cancion::class.java)
                    if (cancion != null) {
                        canciones.add(cancion)
                    }
                }
                isLoading=false
                Log.d("Firebase", canciones.size.toString())
            }

            override fun onCancelled(error: DatabaseError) {
                Log.e("Firebase", "Error: ${error.message}")
            }
        })
    }
}