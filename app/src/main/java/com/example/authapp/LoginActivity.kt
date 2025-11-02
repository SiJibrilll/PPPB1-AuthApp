package com.example.authapp

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.authapp.databinding.ActivityLoginBinding

class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding
    private lateinit var prefManager: PrefManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)
        prefManager = PrefManager.getInstance(this)

        with(binding) {
            btnLogin.setOnClickListener {
                val user = edtUsername.text.toString()
                val pass = edtPassword.text.toString()

                when {
                    user.isEmpty() || pass.isEmpty() ->
                        toast("Mohon isi semua data")
                    isValidLogin(user, pass) -> {
                        prefManager.setLoggedIn(true)
                        toast("Login berhasil")
                        startActivity(Intent(this@LoginActivity, MainActivity::class.java))
                        finish()
                    }
                    else -> toast("Username atau password salah")
                }
            }

            txtRegister.setOnClickListener {
                startActivity(Intent(this@LoginActivity, RegisterActivity::class.java))
            }
        }
    }

    private fun isValidLogin(username: String, password: String): Boolean =
        username == prefManager.getUsername() && password == prefManager.getPassword()

    private fun toast(msg: String) =
        Toast.makeText(this, msg, Toast.LENGTH_SHORT).show()
}
