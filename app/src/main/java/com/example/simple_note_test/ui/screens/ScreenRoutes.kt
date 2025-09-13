package com.example.simple_note_test.ui.screens

sealed class ScreenRoutes(val route: String) {
    object Onboarding : ScreenRoutes("onboarding")
    object Login : ScreenRoutes("auth/login")
    object Register : ScreenRoutes("auth/register")
    object Forgot : ScreenRoutes("auth/forgot")
    object Home : ScreenRoutes("home")
    object NoteDetail : ScreenRoutes("note/detail/{id}") {
        fun createRoute(id: String) = "note/detail/$id"
    }
    object NoteEdit : ScreenRoutes("note/edit/{id?}") {
        fun createRoute(id: String? = null) = if (id != null) "note/edit/$id" else "note/edit"
    }
    object Settings : ScreenRoutes("settings")
    object ChangePassword : ScreenRoutes("settings/change-password")
    object LogoutConfirm : ScreenRoutes("logout-confirm")
}

