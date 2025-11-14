package com.example.bt02_3

import android.content.Intent
import android.os.Bundle
import android.util.Patterns
import android.widget.Button
import android.widget.EditText
import android.widget.ImageButton
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class RegisterActivity : AppCompatActivity() {

    private lateinit var editName: EditText
    private lateinit var editEmail: EditText
    private lateinit var editPassword: EditText
    private lateinit var btnRegister: ImageButton
    private lateinit var btnForgetPassword: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)
        bindViews()
        setupListeners()
    }

    private fun bindViews() {
        editName = findViewById(R.id.username)
        editEmail = findViewById(R.id.editEmailAddress)
        editPassword = findViewById(R.id.editPassword)
        btnRegister = findViewById(R.id.navButton)
        btnForgetPassword = findViewById(R.id.forgetPassword)
    }

    private fun setupListeners() {
        btnRegister.setOnClickListener { attemptRegister() }
        btnForgetPassword.setOnClickListener { toast("Password recovery (demo)") }
    }

    private fun attemptRegister() {
        val name = editName.text.toString().trim()
        val email = editEmail.text.toString().trim()
        val password = editPassword.text.toString()

        if (name.length < 2) {
            toast("Name too short")
            return
        }
        if (!isValidEmail(email)) {
            toast("Invalid email")
            return
        }
        if (password.length < 6) {
            toast("Password too short")
            return
        }
        toast("Register success (demo)")
        startActivity(Intent(this, LoginActivity::class.java))
        // TODO: Persist user or call backend
    }

    private fun isValidEmail(value: String): Boolean =
        value.isNotEmpty() && Patterns.EMAIL_ADDRESS.matcher(value).matches()

    private fun toast(msg: String) {
        Toast.makeText(this, msg, Toast.LENGTH_SHORT).show()
    }
}
