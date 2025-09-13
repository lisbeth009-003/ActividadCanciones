package com.upn.movil3431

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.pointer.motionEventSpy
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.ViewModel
import com.google.firebase.Firebase
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.ValueEventListener
import com.google.firebase.database.database
import com.upn.movil3431.ViewModels.CancionesListViewModel
import com.upn.movil3431.entities.Cancion
import com.upn.movil3431.ui.theme.Movil3431Theme

class ActividadDataBaseActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

//        val cancionesToFillDatabase = listOf(
//            Cancion("", "Bad Guy", "Billie Eilish"),
//            Cancion("", "Levitating", "Dua Lipa"),
//            Cancion("", "Perfect", "Ed Sheeran"),
//            Cancion("", "Shallow", "Lady Gaga & Bradley Cooper"),
//            Cancion("", "Lose Yourself", "Eminem"),
//            Cancion("", "Viva La Vida", "Coldplay"),
//            Cancion("", "Back in Black", "AC/DC"),
//            Cancion("", "Stairway to Heaven", "Led Zeppelin"),
//            Cancion("", "Seven Nation Army", "The White Stripes"),
//            Cancion("", "Yesterday", "The Beatles"),
//            Cancion("", "Happy", "Pharrell Williams"),
//            Cancion("", "Thinking Out Loud", "Ed Sheeran"),
//            Cancion("", "Don’t Stop the Music", "Rihanna"),
//            Cancion("", "Believer", "Imagine Dragons")
//        )
//
//        val database = Firebase.database
//        val ref = database.reference
//
//        for (item in cancionesToFillDatabase) {
//            val newChild = ref.child("canciones").push()
//            item.id = newChild.key.toString()
//           newChild.setValue(item)
//        }

        setContent {
            Movil3431Theme {

                val ViewModel: CancionesListViewModel by viewModels()

                LaunchedEffect(key1 =Unit ) {
                    ViewModel.loadCanciones()
                }



                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding),
                        contentAlignment = Alignment.Center
                    ) {

                        if (ViewModel.isLoading) {
                            CircularProgressIndicator()

                        } else {


                            LazyColumn {
                                items(ViewModel.canciones) { cancion ->
                                    Text(text = "${cancion.nombre} - ${cancion.artista}")
                                }
                            }
                        }
                    }
                }
            }
        }

    }
}
