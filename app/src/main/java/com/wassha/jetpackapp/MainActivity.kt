package com.wassha.jetpackapp

import android.R.attr.text
import android.annotation.SuppressLint
import android.os.Bundle
import android.util.Log
import android.widget.CheckBox
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Devices
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.ViewModelProvider
import com.wassha.jetpackapp.repository.NotesRepository
import com.wassha.jetpackapp.room.NotesDB
import com.wassha.jetpackapp.ui.theme.JetpackAppTheme
import com.wassha.jetpackapp.viewmodel.NoteViewModel
import com.wassha.jetpackapp.viewmodel.NoteViewModelFactory
import androidx.compose.runtime.livedata.observeAsState
import androidx.core.graphics.toColorInt
import com.wassha.jetpackapp.room.Note
import com.wassha.jetpackapp.screens.DisplayDialog
import com.wassha.jetpackapp.screens.DisplayNotesList

class MainActivity : ComponentActivity() {
    @SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        //Room DB
        val database = NotesDB.getInstance(applicationContext)

        //Repository
        val repository = NotesRepository(database.notesDao)

        //ViewModelFactory

        val viewModelFactory = NoteViewModelFactory(repository)

        //ViewModel
        val noteViewModel = ViewModelProvider(
            this,
            viewModelFactory
        )[NoteViewModel::class.java]




        setContent {
            JetpackAppTheme {

                //Scaffold
                Scaffold(
                    floatingActionButton = {MyFAB(viewModel = noteViewModel)}
                ) { //Display all records in Room DB
                    val notes by noteViewModel.allNotes. observeAsState(emptyList())
                    DisplayNotesList(notes = notes)
                }




            }
        }
    }
}

@Composable
fun MyFAB(viewModel: NoteViewModel){

    //Controlling dialog appearance
    var showDialog by remember {
        mutableStateOf(false)
    }

    DisplayDialog(
        viewModel = viewModel,
        showDialog = showDialog
    ) {
        showDialog = false
    }
    FloatingActionButton(
        onClick = { showDialog = true },
        contentColor = Color.White,
        containerColor = Color.Green

    ) {
        Icon(
            imageVector = Icons.Filled.Add,
            contentDescription = "Add Note"
        )
    }
}

