package com.grupo.biblioteca.ui.auth

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth
import com.grupo.biblioteca.MainActivity
import com.grupo.biblioteca.databinding.ActivityRegisterBinding

class RegisterActivity : AppCompatActivity() {

    private lateinit var binding: ActivityRegisterBinding
    private lateinit var auth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityRegisterBinding.inflate(layoutInflater)
        setContentView(binding.root)
        auth = FirebaseAuth.getInstance()

        binding.btnRegistrar.setOnClickListener {
            val nombre = binding.etNombre.text.toString().trim()
            val email = binding.etEmail.text.toString().trim()
            val password = binding.etPassword.text.toString().trim()
            val confirmar = binding.etConfirmar.text.toString().trim()

            if (nombre.isEmpty()) { binding.etNombre.error = "Ingresa tu nombre"; return@setOnClickListener }
            if (email.isEmpty()) { binding.etEmail.error = "Ingresa tu correo"; return@setOnClickListener }
            if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) { binding.etEmail.error = "Correo inválido"; return@setOnClickListener }
            if (password.isEmpty()) { binding.etPassword.error = "Ingresa una contraseña"; return@setOnClickListener }
            if (password.length < 6) { binding.etPassword.error = "Mínimo 6 caracteres"; return@setOnClickListener }
            if (password != confirmar) { binding.etConfirmar.error = "Las contraseñas no coinciden"; return@setOnClickListener }

            binding.progressBar.visibility = View.VISIBLE
            binding.btnRegistrar.isEnabled = false

            auth.createUserWithEmailAndPassword(email, password)
                .addOnSuccessListener {
                    startActivity(Intent(this, MainActivity::class.java))
                    finish()
                }
                .addOnFailureListener {
                    binding.progressBar.visibility = View.GONE
                    binding.btnRegistrar.isEnabled = true
                    Toast.makeText(this, "Error: ${it.message}", Toast.LENGTH_SHORT).show()
                }
        }

        binding.tvLogin.setOnClickListener { finish() }
    }
}
