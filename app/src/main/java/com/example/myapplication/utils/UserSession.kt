package com.example.myapplication.utils

object UserSession {
    // Stocke l'ID de l'utilisateur connecté. -1 signifie "personne".
    var currentUserId: Int = -1

    fun isLoggedIn(): Boolean {
        return currentUserId != -1
    }

    fun logout() {
        currentUserId = -1
    }
}
