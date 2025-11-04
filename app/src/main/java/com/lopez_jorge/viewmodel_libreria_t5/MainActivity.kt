package com.lopez_jorge.viewmodel_libreria_t5


import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.lopez_jorge.viewmodel_libreria_t5.navigation.Navigation
import com.lopez_jorge.viewmodel_libreria_t5.ui.theme.Viewmodel_libreria_t5Theme
import com.lopez_jorge.viewmodel_libreria_t5.viewmodel.BookViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Si se necesita el ViewModel en una variable no puede declararse dentro de un componente @Composable
        val bookViewModel by viewModels<BookViewModel>()

        setContent {
            Viewmodel_libreria_t5Theme {
                // A surface container using the 'background' color from the theme
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    Navigation(bookViewModel)
                    // Si solo se necesita el View Model en un lugar se puede declarar al llamar al componente
                    //Navigation(BookViewModel())
                }
            }
        }
    }
}

