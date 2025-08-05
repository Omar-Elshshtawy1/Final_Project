package com.example.final_project.ui.auth

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.final_project.R
import com.example.final_project.RecipeActivity
import com.example.final_project.dp.SharedPreference

class AuthActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val sharedPrefs = SharedPreference(this)

        if (sharedPrefs.isLoggedIn()) {
            val intent = Intent(this, RecipeActivity::class.java)
            startActivity(intent)
            finish()
        } else {
            setContentView(R.layout.activity_auth)
        }

    }
}
