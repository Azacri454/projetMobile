package com.example.myapplication.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.data.AppDatabase
import com.example.myapplication.data.UserEntity
import com.example.myapplication.utils.UserSession
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class UserViewModel(application: Application) : AndroidViewModel(application) {

    private val userDao = AppDatabase.getDatabase(application).userDao()

    // État de connexion
    private val _loginState = MutableStateFlow<LoginState>(LoginState.Idle)
    val loginState: StateFlow<LoginState> = _loginState

    // État de l'utilisateur courant (pour le profil)
    private val _currentUser = MutableStateFlow<UserEntity?>(null)
    val currentUser: StateFlow<UserEntity?> = _currentUser
    
    // Message de succès ou d'erreur pour le profil
    private val _profileUpdateStatus = MutableStateFlow<String?>(null)
    val profileUpdateStatus: StateFlow<String?> = _profileUpdateStatus
    
    // Initialisation : charger l'utilisateur si connecté
    init {
        if (UserSession.isLoggedIn()) {
            loadCurrentUser()
        }
    }
    
    fun loadCurrentUser() {
        val userId = UserSession.currentUserId
        if (userId != -1) {
            viewModelScope.launch {
                _currentUser.value = userDao.getUserById(userId)
            }
        }
    }

    fun signup(name: String, email: String, password: String) {
        viewModelScope.launch {
            _loginState.value = LoginState.Loading
            try {
                // Vérifier si l'email existe déjà
                val existingUser = userDao.getUserByEmail(email)
                if (existingUser != null) {
                    _loginState.value = LoginState.Error("Email already exists")
                } else {
                    val newUser = UserEntity(name = name, email = email, password = password)
                    // Récupérer l'ID généré lors de l'insertion
                    val newUserId = userDao.insertUser(newUser)
                    
                    // CONNECTER AUTOMATIQUEMENT L'UTILISATEUR
                    UserSession.currentUserId = newUserId.toInt()
                    loadCurrentUser() // Charger les infos
                    
                    _loginState.value = LoginState.Success
                }
            } catch (e: Exception) {
                _loginState.value = LoginState.Error(e.message ?: "Unknown error")
            }
        }
    }

    fun login(email: String, password: String) {
        viewModelScope.launch {
            _loginState.value = LoginState.Loading
            try {
                val user = userDao.login(email, password)
                if (user != null) {
                    // STOCKER LA SESSION DE L'UTILISATEUR
                    UserSession.currentUserId = user.id
                    _currentUser.value = user // Charger directement
                    _loginState.value = LoginState.Success
                } else {
                    _loginState.value = LoginState.Error("Invalid email or password")
                }
            } catch (e: Exception) {
                _loginState.value = LoginState.Error(e.message ?: "Unknown error")
            }
        }
    }
    
    fun updateUser(name: String, email: String, newPassword: String) {
        val userId = UserSession.currentUserId
        if (userId == -1) return
        
        viewModelScope.launch {
            try {
                // Récupérer l'utilisateur actuel pour avoir son ancien mot de passe
                val current = userDao.getUserById(userId) ?: return@launch
                
                // Si le champ "nouveau mot de passe" est vide, on garde l'ancien
                val finalPassword = if (newPassword.isBlank()) current.password else newPassword
                
                val updatedUser = UserEntity(id = userId, name = name, email = email, password = finalPassword)
                userDao.updateUser(updatedUser)
                
                _currentUser.value = updatedUser
                _profileUpdateStatus.value = "Profile updated successfully!"
            } catch (e: Exception) {
                _profileUpdateStatus.value = "Error updating profile"
            }
        }
    }
    
    fun resetProfileStatus() {
        _profileUpdateStatus.value = null
    }
    
    fun logout() {
        UserSession.logout()
        _currentUser.value = null
        _loginState.value = LoginState.Idle
    }
    
    fun resetState() {
        _loginState.value = LoginState.Idle
    }
}

sealed class LoginState {
    object Idle : LoginState()
    object Loading : LoginState()
    object Success : LoginState()
    data class Error(val message: String) : LoginState()
}
