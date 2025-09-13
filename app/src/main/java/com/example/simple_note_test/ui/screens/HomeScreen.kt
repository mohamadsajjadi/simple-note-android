package com.example.simple_note_test.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.simple_note_test.ui.components.NoteCard
import com.example.simple_note_test.util.NetworkResult

@Composable
fun HomeScreen(navController: NavController, viewModel: HomeViewModel = hiltViewModel()) {
    val notesState by viewModel.notesState.collectAsState()

    // Redirect to Login if no access token
    LaunchedEffect(notesState) {
        if (notesState is NetworkResult.Error && (notesState as NetworkResult.Error).message.contains("No access token found")) {
            navController.navigate(ScreenRoutes.Login.route) {
                popUpTo(0) { inclusive = true }
            }
        }
    }

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(onClick = { navController.navigate(ScreenRoutes.NoteEdit.route) }) {
                Icon(imageVector = Icons.Filled.Add, contentDescription = "Add Note")
            }
        }
    ) { padding ->
        Box(modifier = Modifier.fillMaxSize().padding(padding)) {
            when (notesState) {
                is NetworkResult.Loading -> {
                    CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
                }
                is NetworkResult.Error -> {
                    Text(
                        text = (notesState as NetworkResult.Error).message,
                        color = MaterialTheme.colorScheme.error,
                        modifier = Modifier.align(Alignment.Center)
                    )
                }
                is NetworkResult.Success -> {
                    val notes = (notesState as NetworkResult.Success<List<com.example.simple_note_test.data.models.NoteResponse>>).data
                    if (notes.isEmpty()) {
                        Text(
                            text = "No notes yet.",
                            modifier = Modifier.align(Alignment.Center)
                        )
                    } else {
                        LazyColumn(modifier = Modifier.fillMaxSize()) {
                            items(notes) { note ->
                                NoteCard(
                                    title = note.title,
                                    preview = note.content,
                                    lastEdited = note.last_edited,
                                    onClick = { navController.navigate(ScreenRoutes.NoteDetail.createRoute(note.id)) },
                                    modifier = Modifier.padding(8.dp)
                                )
                            }
                        }
                    }
                }
                else -> {
                    // Handle Idle or unknown state
                }
            }
        }
    }
}
