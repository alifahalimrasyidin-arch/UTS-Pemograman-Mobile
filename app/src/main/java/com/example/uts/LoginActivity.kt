package com.example.uts

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.text.Editable
import android.text.SpannableString
import android.text.Spanned
import android.text.TextWatcher
import android.text.method.LinkMovementMethod
import android.text.style.ClickableSpan
import android.text.style.ForegroundColorSpan
import android.view.View
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText
import com.google.android.material.textfield.TextInputLayout

class LoginActivity : AppCompatActivity() {

    private lateinit var etEmail: TextInputEditText
    private lateinit var etPassword: TextInputEditText

    private lateinit var tilEmail: TextInputLayout
    private lateinit var tilPassword: TextInputLayout

    private lateinit var btnLogin: MaterialButton
    private lateinit var tvRegister: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        // Bind
        etEmail = findViewById(R.id.etEmail)
        etPassword = findViewById(R.id.etPassword)

        tilEmail = findViewById(R.id.tilEmail)
        tilPassword = findViewById(R.id.tilPassword)

        btnLogin = findViewById(R.id.btnLogin)
        tvRegister = findViewById(R.id.tvRegister)


        //  REAL-TIME EMAIL VALIDATION

        etEmail.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) {}
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                if (!s.toString().contains("@")) {
                    tilEmail.error = "Email tidak valid"
                } else {
                    tilEmail.error = null
                }
            }
        })


        //  LOGIN BUTTON

        btnLogin.setOnClickListener {

            val email = etEmail.text.toString().trim()
            val pass = etPassword.text.toString()

            var valid = true

            if (email.isEmpty()) {
                tilEmail.error = "Wajib diisi"
                valid = false
            }

            if (pass.isEmpty()) {
                tilPassword.error = "Wajib diisi"
                valid = false
            }

            if (valid) {
                val sp = getSharedPreferences("user", MODE_PRIVATE)
                val savedEmail = sp.getString("email", "")
                val savedPass = sp.getString("password", "")

                if (email == savedEmail && pass == savedPass) {
                    startActivity(Intent(this, MainActivity::class.java))
                    finish()
                } else {
                    Toast.makeText(this, "Email / Password salah", Toast.LENGTH_SHORT).show()
                }
            }
        }


        // TEXT REGISTER

        val text = "Belum punya akun? Register"
        val spannable = SpannableString(text)

        val start = text.indexOf("Register")
        val end = start + "Register".length

        // warna biru
        spannable.setSpan(
            ForegroundColorSpan(Color.parseColor("#2196F3")),
            start,
            end,
            Spanned.SPAN_EXCLUSIVE_EXCLUSIVE
        )

        //  "Register"
        spannable.setSpan(object : ClickableSpan() {
            override fun onClick(widget: View) {
                startActivity(Intent(this@LoginActivity, RegisterActivity::class.java))
            }
        }, start, end, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE)

        tvRegister.text = spannable
        tvRegister.movementMethod = LinkMovementMethod.getInstance()
    }
}