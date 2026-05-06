package com.example.uts

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton

class MainActivity : AppCompatActivity() {

    private lateinit var tvNama: TextView
    private lateinit var btnDaftar: MaterialButton

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Bind view
        tvNama = findViewById(R.id.tvNama)
        btnDaftar = findViewById(R.id.btnDaftar)

        // Ambil data user dari SharedPreferences
        val sp = getSharedPreferences("user", MODE_PRIVATE)
        val nama = sp.getString("nama", "User")

        // Set nama ke UI
        tvNama.text = "Selamat Datang, $nama"

        // Klik button → pindah ke FormActivity
        btnDaftar.setOnClickListener {
            val intent = Intent(this, FromActivity::class.java)
            startActivity(intent)
        }
    }
}