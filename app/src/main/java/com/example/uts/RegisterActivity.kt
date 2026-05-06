package com.example.uts

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText
import com.google.android.material.textfield.TextInputLayout

class RegisterActivity : AppCompatActivity() {

    private lateinit var etNama: TextInputEditText
    private lateinit var etEmail: TextInputEditText
    private lateinit var etPassword: TextInputEditText
    private lateinit var etConfirm: TextInputEditText

    private lateinit var tilNama: TextInputLayout
    private lateinit var tilEmail: TextInputLayout
    private lateinit var tilPassword: TextInputLayout
    private lateinit var tilConfirm: TextInputLayout

    private lateinit var btnRegister: MaterialButton

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        // Bind
        etNama = findViewById(R.id.etNama)
        etEmail = findViewById(R.id.etEmail)
        etPassword = findViewById(R.id.etPassword)
        etConfirm = findViewById(R.id.etConfirm)

        tilNama = findViewById(R.id.tilNama)
        tilEmail = findViewById(R.id.tilEmail)
        tilPassword = findViewById(R.id.tilPassword)
        tilConfirm = findViewById(R.id.tilConfirm)

        btnRegister = findViewById(R.id.btnRegister)

        // 🔥 REAL-TIME EMAIL
        etEmail.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) {}
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                if(!s.toString().contains("@")){
                    tilEmail.error = "Email tidak valid"
                } else {
                    tilEmail.error = null
                }
            }
        })

        // REAL-TIME CONFIRM PASSWORD
        etConfirm.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) {}
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                if(etPassword.text.toString() != s.toString()){
                    tilConfirm.error = "Password tidak sama"
                } else {
                    tilConfirm.error = null
                }
            }
        })

        btnRegister.setOnClickListener {

            val nama = etNama.text.toString().trim()
            val email = etEmail.text.toString().trim()
            val pass = etPassword.text.toString()
            val confirm = etConfirm.text.toString()

            var valid = true

            // VALIDASI
            if(nama.isEmpty()){
                tilNama.error = "Nama wajib diisi"
                valid = false
            } else tilNama.error = null

            if(email.isEmpty() || !email.contains("@")){
                tilEmail.error = "Email tidak valid"
                valid = false
            } else tilEmail.error = null

            if(pass.length < 6){
                tilPassword.error = "Minimal 6 karakter"
                valid = false
            } else tilPassword.error = null

            if(pass != confirm){
                tilConfirm.error = "Password tidak sama"
                valid = false
            } else tilConfirm.error = null

            // SIMPAN DATA
            if(valid){
                val sp = getSharedPreferences("user", MODE_PRIVATE)
                sp.edit()
                    .putString("nama", nama)
                    .putString("email", email)
                    .putString("password", pass)
                    .apply()

                Toast.makeText(this, "Register berhasil", Toast.LENGTH_SHORT).show()
                finish()
            }
        }
    }
}