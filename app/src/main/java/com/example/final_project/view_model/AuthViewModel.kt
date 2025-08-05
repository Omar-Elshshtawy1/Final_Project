package com.example.final_project.view_model

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.example.final_project.dp.SharedPreference

class AuthViewModel(application: Application) : AndroidViewModel(application) {

    private val prefs = SharedPreference(application)

    private val _loginStatus = MutableLiveData<Boolean>()
    val loginStatus: LiveData<Boolean> get() = _loginStatus

    private val _registerStatus = MutableLiveData<Boolean>()
    val registerStatus: LiveData<Boolean> get() = _registerStatus

    fun register(username: String, email: String, password: String,confirmPassword: String) {
        if (username.isNotEmpty() && email.isNotEmpty() && password.isNotEmpty()) {
            prefs.saveUser(username, email,password,confirmPassword )
            prefs.setLoggedIn(true)
            _registerStatus.value = true
        } else {
            _registerStatus.value = false
        }
    }

    fun login(email: String, password: String) {
        val savedEmail = prefs.getEmail()
        val savedPassword = prefs.getPassword()

        if (email == savedEmail && password == savedPassword) {
            prefs.setLoggedIn(true)
            _loginStatus.value = true
        } else {
            _loginStatus.value = false
        }
    }


    fun logout() {
        prefs.clearUser()
        _loginStatus.value = false
    }

    fun isLoggedIn() : Boolean{
        return prefs.isLoggedIn()
    }

    fun getUsername(): String? = prefs.getUserName()
    fun getEmail(): String? = prefs.getEmail()
}
