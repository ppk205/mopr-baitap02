package com.example.bt02_3

import android.content.Intent
import android.os.Bundle
import android.util.Patterns
import android.widget.Button
import android.widget.EditText
import android.widget.ImageButton
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class LoginActivity : AppCompatActivity() {

    private lateinit var editEmail: EditText
    private lateinit var editPassword: EditText
    private lateinit var btnLogin: ImageButton
    private lateinit var btnGoogle: Button
    private lateinit var btnFacebook: Button
    private lateinit var btnRegister: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        bindViews()
        setupListeners()
    }

    private fun bindViews() {
        editEmail = findViewById(R.id.editEmailAddress)
        editPassword = findViewById(R.id.editPassword)
        btnLogin = findViewById(R.id.loginButton)
        btnGoogle = findViewById(R.id.googleBtn)        // Adjust id if different
        btnFacebook = findViewById(R.id.facebookBtn)     // Adjust id if different
        btnRegister = findViewById(R.id.regBtn)     // Adjust id if different
    }

    private fun setupListeners() {
        btnLogin.setOnClickListener { attemptLogin() }
        btnGoogle.setOnClickListener { socialLogin("Google") }
        btnFacebook.setOnClickListener { socialLogin("Facebook") }
        btnRegister.setOnClickListener { navigateRegister() }
    }

    private fun attemptLogin() {
        val email = editEmail.text.toString().trim()
        val password = editPassword.text.toString()

        if (!isValidEmail(email)) {
            toast("Invalid email")
            return
        }
        if (password.length < 6) {
            toast("Password too short")
            return
        }
        toast("Login success (demo)")
        // TODO: Replace with real auth flow
    }

    private fun socialLogin(provider: String) {
        toast("$provider login (demo)")
        // TODO: Integrate SDK
    }

    private fun navigateRegister() {
        startActivity(Intent(this, RegisterActivity::class.java))
    }

    private fun isValidEmail(value: String): Boolean =
        value.isNotEmpty() && Patterns.EMAIL_ADDRESS.matcher(value).matches()

    private fun toast(msg: String) {
        Toast.makeText(this, msg, Toast.LENGTH_SHORT).show()
    }
}
