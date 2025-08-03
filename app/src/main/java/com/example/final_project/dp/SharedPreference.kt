package com.example.final_project.dp

import android.content.Context
import android.content.SharedPreferences

class SharedPreference(context: Context) {

    private val prefs: SharedPreferences = context.getSharedPreferences("user_prefs", Context.MODE_PRIVATE)

    fun saveLoginState(isLoggedIn: Boolean) {
        prefs.edit().putBoolean("is_logged_in", isLoggedIn).apply()
    }

    fun isLoggedIn(): Boolean {
        return prefs.getBoolean("is_logged_in", false)
    }

    fun saveUser(name: String,email:String, password: String, confirmPassword: String) {
        prefs.edit().apply {

            putString("email",email)
            putString("user_name", name)
            putString("password", password)
            putString("confirm_password",confirmPassword)
            apply()
        }
    }

    fun getUserName(): String? {
        return prefs.getString("user_name", null)
    }

    fun getPassword(): String? {
        return prefs.getString("password", null)
    }
    fun getConfirmPassword(): String? {
        return prefs.getString("confirm_password", null)
    }

    fun getEmail(): String? {
        return prefs.getString("email", null)
    }
    fun clearUser() {
        prefs.edit().clear().apply()
    }
}