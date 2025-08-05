package com.example.project_ditaa

import android.content.ContentProvider.PipeDataWriter
import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.*
private lateinit var username : EditText
private lateinit var password : EditText
private lateinit var login : Button
private lateinit var usr : String
private lateinit var pwd : String


class MainActivity : AppCompatActivity() {

    private lateinit var dbHelper: UserDatabaseHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        dbHelper = UserDatabaseHelper(this)

        val etUsername = findViewById<EditText>(R.id.text2)
        val etPassword = findViewById<EditText>(R.id.text6)
        val btnLogin = findViewById<Button>(R.id.btnLogin1)


        btnLogin.setOnClickListener {
            val username = etUsername.text.toString()
            val password = etPassword.text.toString()

            if (username.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Harap isi semua filed", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            val isValid = dbHelper.checkUser(username, password)
            if (isValid) {
                Toast.makeText(this, "Login berhasil", Toast.LENGTH_SHORT).show()
                val intent = Intent(this, home::class.java)

                intent.putExtra("username", username) // Kirim data username
                startActivity(intent)
                //tutup MainActivity agar tidak bisa balik pakai tombol back
                finish()
            } else {
                Toast.makeText(this, "login gagal: user tidak ditemukan", Toast.LENGTH_SHORT).show()
            }
        }

    }
}