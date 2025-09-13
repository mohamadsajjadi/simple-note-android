package com.example.simple_note_test.ui.screens

import androidx.lifecycle.ViewModel
import com.example.simple_note_test.data.local.TokenStorage
import com.example.simple_note_test.data.repos.UserRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class SettingsViewModel @Inject constructor(
    private val userRepository: UserRepository,
    private val tokenStorage: TokenStorage
) : ViewModel() {
    // Add settings/profile logic here

    fun logout() {
        tokenStorage.clearTokens()
    }
}
