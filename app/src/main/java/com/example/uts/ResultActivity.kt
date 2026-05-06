package com.example.uts

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton

class ResultActivity : AppCompatActivity() {

    private lateinit var tvNama: TextView
    private lateinit var tvEmail: TextView
    private lateinit var tvHp: TextView
    private lateinit var tvGender: TextView
    private lateinit var tvSeminar: TextView
    private lateinit var btnBack: MaterialButton

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_result)

        tvNama = findViewById(R.id.tvNama)
        tvEmail = findViewById(R.id.tvEmail)
        tvHp = findViewById(R.id.tvHp)
        tvGender = findViewById(R.id.tvGender)
        tvSeminar = findViewById(R.id.tvSeminar)
        btnBack = findViewById(R.id.btnBack)

        val nama = intent.getStringExtra("nama")
        val email = intent.getStringExtra("email")
        val hp = intent.getStringExtra("hp")
        val gender = intent.getStringExtra("gender")
        val seminar = intent.getStringExtra("seminar")


        tvNama.text = "Nama: $nama"
        tvEmail.text = "Email: $email"
        tvHp.text = "No HP: $hp"
        tvGender.text = "Gender: $gender"
        tvSeminar.text = "Seminar: $seminar"

        // Button balik ke Main
        btnBack.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
            startActivity(intent)
            finish()
        }
    }
}