package com.example.apitesting.ui.screens


//import android.util.Log
//import androidx.compose.foundation.layout.Arrangement
//import androidx.compose.foundation.layout.Box
//import androidx.compose.foundation.layout.Column
//import androidx.compose.foundation.layout.Row
//import androidx.compose.foundation.layout.fillMaxSize
//import androidx.compose.foundation.lazy.LazyColumn
//import androidx.compose.material3.Button
//import androidx.compose.material3.CircularProgressIndicator
//import androidx.compose.material3.ListItem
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
//import com.example.apitesting.utils.UiState
//import com.example.apitesting.viewmodel.NotesViewModel
//import java.time.LocalDateTime
//import java.time.format.DateTimeFormatter
//
//@Composable
//fun NotesScreen(viewModel: NotesViewModel = hiltViewModel(),navController: NavController) {
//
//    var title by remember { mutableStateOf("") }
//    var content by remember { mutableStateOf("") }
//
//    val state by viewModel.notesState.collectAsState()
//    LaunchedEffect(Unit) {
//        viewModel.loadNotes()
//    }
//
//
//    Column(
//        modifier = Modifier.fillMaxSize(),
//        verticalArrangement = Arrangement.Top,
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
//            viewModel.createNote(title= title, content=content)
//
//        }) {
//            Text("Add Note")
//        }
//
//        when(state){
//
//            is UiState.Loading -> {
//                CircularProgressIndicator()
//            }
//
//            is UiState.Success -> {
//                val notes = (state as UiState.Success).data
//                notes.forEach {
//                    Log.d("NOTES_DEBUG", "title=${it.title}, content=${it.content}")
//                }
//
//                // show notes list
//                LazyColumn() {
//                    items(notes.size) { index ->
//                        val Notestitle = notes[index].title
//                        val Notescontent = notes[index].content
//                        val date_time = LocalDateTime.parse(notes[index].created_at, DateTimeFormatter.ISO_DATE_TIME).format(DateTimeFormatter.ofPattern("dd MMM yyyy, hh:mm a"))
//                        Box(contentAlignment = Alignment.Center, modifier = Modifier){
//                        ListItem(
//                            headlineContent = { Text(Notestitle) },
//                            supportingContent = { Text(Notescontent) },
//                            overlineContent = {Text(date_time.toString())}
//
//
//                        )
//                            Row(){
//                                Button(
//                                    onClick = {
//                                        navController.navigate(Routes.DETAIL+"/${notes[index].id}")
//                                    }
//                                ) {
//                                    Text("edit")
//                                }
//                                Button(
//                                    onClick = {
//                                        viewModel.deleteNote(notes[index].id)
//                                    }
//                                ) {
//                                    Text("delete")
//                                }
//                            }
//                        }
//
//                    }
//                }
//            }
//
//            is UiState.Error -> {
//                Text((state as UiState.Error).message)
//            }
//
//            else -> {}
//        }
//    }
//}



import android.util.Log
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.outlined.Delete
import androidx.compose.material.icons.outlined.Edit
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.apitesting.ui.navigation.Routes
import com.example.apitesting.utils.UiState
import com.example.apitesting.viewmodel.NotesViewModel
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NotesScreen(
    viewModel: NotesViewModel = hiltViewModel(),
    navController: NavController
) {
    val state by viewModel.notesState.collectAsState()
    var showAddNoteSheet by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        viewModel.loadNotes()
    }

    // Scaffold gives us the professional app structure (TopBar, FAB, Background)
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        "My Brain Dump 🧠",
                        fontWeight = FontWeight.Bold,
                        style = MaterialTheme.typography.headlineMedium
                    )
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background
                )
            )
        },
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = { showAddNoteSheet = true },
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary,
                shape = RoundedCornerShape(16.dp) // Modern rounded look
            ) {
                Icon(Icons.Filled.Add, contentDescription = "Add Note")
                Spacer(modifier = Modifier.width(8.dp))
                Text("New Note")
            }
        },
        containerColor = MaterialTheme.colorScheme.background
    ) { paddingValues ->

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            when (val currentState = state) {
                is UiState.Loading -> {
                    CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
                }

                is UiState.Success -> {
                    val notes = currentState.data

                    if (notes.isEmpty()) {
                        // Gen Z empty state
                        Text(
                            text = "It's quiet in here... ✨\nDrop a note!",
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.align(Alignment.Center),
                            textAlign = androidx.compose.ui.text.style.TextAlign.Center
                        )
                    } else {
                        LazyColumn(
                            modifier = Modifier.fillMaxSize(),
                            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 8.dp, bottom = 88.dp),
                            verticalArrangement = Arrangement.spacedBy(16.dp) // Perfect spacing between cards
                        ) {
                            // Idiomatic Compose: Use items(list) instead of items(list.size)
                            items(notes, key = { it.id }) { note ->
                                NoteCard(
                                    title = note.title,
                                    content = note.content,
                                    dateString = note.created_at,
                                    onEdit = { navController.navigate(Routes.DETAIL + "/${note.id}") },
                                    onDelete = { viewModel.deleteNote(note.id) }
                                )
                            }
                        }
                    }
                }

                is UiState.Error -> {
                    Text(
                        text = "Oops: ${currentState.message} 🫠",
                        color = MaterialTheme.colorScheme.error,
                        modifier = Modifier.align(Alignment.Center)
                    )
                }

                else -> {}
            }
        }
    }

    // The sleek bottom sheet for adding a new note
    if (showAddNoteSheet) {
        AddNoteBottomSheet(
            onDismiss = { showAddNoteSheet = false },
            onSave = { title, content ->
                viewModel.createNote(title = title, content = content)
                showAddNoteSheet = false
            }
        )
    }
}

@Composable
fun NoteCard(
    title: String,
    content: String,
    dateString: String,
    onEdit: () -> Unit,
    onDelete: () -> Unit
) {
    // Format the date safely
    val formattedDate = try {
        val parsed = LocalDateTime.parse(dateString, DateTimeFormatter.ISO_DATE_TIME)
        parsed.format(DateTimeFormatter.ofPattern("MMM dd, hh:mm a"))
    } catch (e: Exception) {
        dateString // Fallback if API sends weird format
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp), // Super sleek large corners
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp) // Flat design is in
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Text(
                text = formattedDate,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f)
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = title,
                style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                color = MaterialTheme.colorScheme.onSurface
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = content,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 4,
                overflow = TextOverflow.Ellipsis
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Action Buttons Row perfectly aligned to the right
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End
            ) {
                IconButton(onClick = onEdit) {
                    Icon(
                        imageVector = Icons.Outlined.Edit,
                        contentDescription = "Edit",
                        tint = MaterialTheme.colorScheme.primary
                    )
                }
                IconButton(onClick = onDelete) {
                    Icon(
                        imageVector = Icons.Outlined.Delete,
                        contentDescription = "Delete",
                        tint = MaterialTheme.colorScheme.error
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddNoteBottomSheet(
    onDismiss: () -> Unit,
    onSave: (String, String) -> Unit
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    var title by remember { mutableStateOf("") }
    var content by remember { mutableStateOf("") }

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = MaterialTheme.colorScheme.surface,
        shape = RoundedCornerShape(topStart = 32.dp, topEnd = 32.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp, vertical = 16.dp)
                // Add padding for keyboard
                .windowInsetsPadding(WindowInsets.ime)
        ) {
            Text(
                text = "New Note ✨",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(16.dp))

            OutlinedTextField(
                value = title,
                onValueChange = { title = it },
                placeholder = { Text("What's it about?") },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                singleLine = true,
                colors = TextFieldDefaults.colors(
                    focusedIndicatorColor = MaterialTheme.colorScheme.primary,
                    unfocusedIndicatorColor = MaterialTheme.colorScheme.outline.copy(alpha = 0.3f),
                    unfocusedContainerColor = MaterialTheme.colorScheme.surface,
                    focusedContainerColor = MaterialTheme.colorScheme.surface
                )
            )

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedTextField(
                value = content,
                onValueChange = { content = it },
                placeholder = { Text("Spill the details...") },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(150.dp),
                shape = RoundedCornerShape(16.dp),
                colors = TextFieldDefaults.colors(
                    focusedIndicatorColor = MaterialTheme.colorScheme.primary,
                    unfocusedIndicatorColor = MaterialTheme.colorScheme.outline.copy(alpha = 0.3f),
                    unfocusedContainerColor = MaterialTheme.colorScheme.surface,
                    focusedContainerColor = MaterialTheme.colorScheme.surface
                )
            )

            Spacer(modifier = Modifier.height(24.dp))

            Button(
                onClick = {
                    if (title.isNotBlank() && content.isNotBlank()) {
                        onSave(title, content)
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(16.dp),
                enabled = title.isNotBlank() && content.isNotBlank()
            ) {
                Text("Save Note", fontWeight = FontWeight.Bold)
            }

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}