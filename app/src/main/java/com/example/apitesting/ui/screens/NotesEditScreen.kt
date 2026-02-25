package com.example.apitesting.ui.screens

//import androidx.compose.foundation.layout.Arrangement
//import androidx.compose.foundation.layout.Column
//import androidx.compose.foundation.layout.fillMaxSize
//import androidx.compose.material3.Button
//import androidx.compose.material3.Text
//import androidx.compose.material3.TextField
//import androidx.compose.runtime.Composable
//import androidx.compose.runtime.LaunchedEffect
//import androidx.compose.runtime.collectAsState
//import androidx.compose.runtime.getValue
//import androidx.compose.runtime.mutableStateOf
//import androidx.compose.runtime.remember
//import androidx.compose.runtime.setValue
//import androidx.compose.ui.Alignment
//import androidx.compose.ui.Modifier
//import androidx.hilt.navigation.compose.hiltViewModel
//import androidx.navigation.NavController
//import com.example.apitesting.ui.navigation.Routes
//import com.example.apitesting.viewmodel.NotesViewModel
//
//
//@Composable
//fun NotesEditScreen(id:Int,navController: NavController,
//                    viewModel: NotesViewModel = hiltViewModel()){
//    var title by remember { mutableStateOf("") }
//    var content by remember { mutableStateOf("") }
//
//    val state by viewModel.notesState.collectAsState()
//    LaunchedEffect(Unit) {
//        viewModel.getonenote(id)
//    }
//
//    Column(
//        modifier = Modifier.fillMaxSize(),
//        verticalArrangement = Arrangement.Center,
//        horizontalAlignment = Alignment.CenterHorizontally
//    ) {
//
//        TextField(
//            value = title,
//            onValueChange = { title = it },
//            label = { Text("Title") }
//        )
//
//        TextField(
//            value = content,
//            onValueChange = { content = it },
//            label = { Text("Content") }
//        )
//
//        Button(onClick = {
//            viewModel.editNote(id,title,content)
//
//            navController.navigate(Routes.NOTES)
//
//
//        }) {
//            Text("Edit Note")
//        }
//    }
//}






import android.util.Log
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.apitesting.data.model.NoteResponse
import com.example.apitesting.utils.UiState
import com.example.apitesting.viewmodel.NotesViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NotesEditScreen(
    id: Int,
    navController: NavController,
    viewModel: NotesViewModel = hiltViewModel()
) {
    var title by remember { mutableStateOf("") }
    var content by remember { mutableStateOf("") }

    val singleState by viewModel.singleNoteState.collectAsState()

    // 1. Fetch the note when the screen opens
    LaunchedEffect(Unit) {
        viewModel.getonenote(id)
    }

    // 2. CRITICAL FIX: Populate the text fields when the backend returns the data!
    LaunchedEffect(singleState) {
        if (singleState is UiState.Success) {
            // NOTE: Depending on how you wrote getonenote(), state.data might be a single note
            // or a list. I'm assuming it's a list here based on your previous screen.
            // Adjust this line if your Success state holds a single Note object!
            val fetchedNote: NoteResponse = (singleState as UiState.Success).data
            Log.d("fetchedNote", fetchedNote.toString())

            if (fetchedNote != null && title.isEmpty() && content.isEmpty()) {
                title = fetchedNote.title
                content = fetchedNote.content
            }
        }
    }

    // A premium Scaffold layout
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Edit Note", color = MaterialTheme.colorScheme.onSurfaceVariant) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                },
                actions = {
                    // The "Save" button moved to the top right like a pro app
                    Button(
                        onClick = {
                            if (title.isNotBlank()) {
                                viewModel.editNote(id, title, content)
                                // Navigate back properly without stacking screens!
                                navController.popBackStack()
                            }
                        },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MaterialTheme.colorScheme.primaryContainer,
                            contentColor = MaterialTheme.colorScheme.onPrimaryContainer
                        ),
                        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                        modifier = Modifier.padding(end = 8.dp)
                    ) {
                        Icon(Icons.Rounded.Check, contentDescription = "Save", modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Save", fontWeight = FontWeight.Bold)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surface
                )
            )
        },
        containerColor = MaterialTheme.colorScheme.surface
    ) { paddingValues ->

        // Show a loading spinner if we are still fetching the note details
        if (singleState is UiState.Loading) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = androidx.compose.ui.Alignment.Center) {
                CircularProgressIndicator()
            }
        } else {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .padding(horizontal = 16.dp)
            ) {
                // Borderless, large Title TextField
                TextField(
                    value = title,
                    onValueChange = { title = it },
                    placeholder = {
                        Text("Title...", style = MaterialTheme.typography.headlineMedium, color = Color.Gray)
                    },
                    textStyle = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold),
                    modifier = Modifier.fillMaxWidth(),
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = Color.Transparent,
                        unfocusedContainerColor = Color.Transparent,
                        focusedIndicatorColor = Color.Transparent, // Hides the ugly underline
                        unfocusedIndicatorColor = Color.Transparent // Hides the ugly underline
                    )
                )

                // Borderless Content TextField that expands to fill the screen
                TextField(
                    value = content,
                    onValueChange = { content = it },
                    placeholder = {
                        Text("Start typing...", style = MaterialTheme.typography.bodyLarge, color = Color.Gray)
                    },
                    textStyle = MaterialTheme.typography.bodyLarge,
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f), // Pushes to the bottom of the screen
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = Color.Transparent,
                        unfocusedContainerColor = Color.Transparent,
                        focusedIndicatorColor = Color.Transparent, // Hides the ugly underline
                        unfocusedIndicatorColor = Color.Transparent // Hides the ugly underline
                    )
                )
            }
        }
    }
}