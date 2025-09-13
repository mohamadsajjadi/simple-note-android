package com.example.simple_note_test.ui.screens

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.navigation.NavController

@Composable
fun NoteEditScreen(navController: NavController, id: String?) {
    Text("Note Edit Screen for ${id ?: "new"} (TODO)")
}

