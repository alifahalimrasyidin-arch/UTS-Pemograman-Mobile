package com.example.uts

import android.app.AlertDialog
import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.util.Patterns
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText
import com.google.android.material.textfield.TextInputLayout

class FromActivity : AppCompatActivity() {

    private lateinit var etNama: TextInputEditText
    private lateinit var etEmail: TextInputEditText
    private lateinit var etHp: TextInputEditText

    private lateinit var tilNama: TextInputLayout
    private lateinit var tilEmail: TextInputLayout
    private lateinit var tilHp: TextInputLayout

    private lateinit var rgGender: RadioGroup
    private lateinit var spinnerSeminar: Spinner
    private lateinit var cbSetuju: CheckBox
    private lateinit var btnSubmit: MaterialButton

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_form)

        // Bind
        etNama = findViewById(R.id.etNama)
        etEmail = findViewById(R.id.etEmail)
        etHp = findViewById(R.id.etHp)

        tilNama = findViewById(R.id.tilNama)
        tilEmail = findViewById(R.id.tilEmail)
        tilHp = findViewById(R.id.tilHp)

        rgGender = findViewById(R.id.rgGender)
        spinnerSeminar = findViewById(R.id.spinnerSeminar)
        cbSetuju = findViewById(R.id.cbSetuju)
        btnSubmit = findViewById(R.id.btnSubmit)

        // Spinner
        val list = arrayOf(
            "AI & Machine Learning",
            "Web Development",
            "Cyber Security",
            "UI/UX Design",
            "Mobile Development"
        )

        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, list)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerSeminar.adapter = adapter

        //  REALTIME EMAIL
        etEmail.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) {}
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                val email = s.toString()

                if (email.isEmpty()) {
                    tilEmail.error = null
                } else if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                    tilEmail.error = "Format email tidak valid"
                } else {
                    tilEmail.error = null
                }
            }
        })

        //  REALTIME HP
        etHp.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) {}
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                val hp = s.toString()

                if (hp.isEmpty()) {
                    tilHp.error = null
                } else if (!hp.matches(Regex("^08[0-9]{8,11}$"))) {
                    tilHp.error = "Format harus 08xxxxxxxx"
                } else {
                    tilHp.error = null
                }
            }
        })

        // SUBMIT
        btnSubmit.setOnClickListener {

            val nama = etNama.text.toString().trim()
            val email = etEmail.text.toString().trim()
            val hp = etHp.text.toString()

            var valid = true

            if (nama.isEmpty()) {
                tilNama.error = "Wajib diisi"
                valid = false
            } else tilNama.error = null

            if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                tilEmail.error = "Email tidak valid"
                valid = false
            } else tilEmail.error = null

            if (!hp.matches(Regex("^08[0-9]{8,11}$"))) {
                tilHp.error = "Format salah"
                valid = false
            } else tilHp.error = null

            if (rgGender.checkedRadioButtonId == -1) {
                Toast.makeText(this, "Pilih gender", Toast.LENGTH_SHORT).show()
                valid = false
            }

            if (!cbSetuju.isChecked) {
                Toast.makeText(this, "Harus menyetujui", Toast.LENGTH_SHORT).show()
                valid = false
            }

            if (valid) {
                val gender = findViewById<RadioButton>(rgGender.checkedRadioButtonId).text.toString()
                val seminar = spinnerSeminar.selectedItem.toString()

                AlertDialog.Builder(this)
                    .setTitle("Konfirmasi")
                    .setMessage("Apakah data sudah benar?")
                    .setPositiveButton("Ya") { _, _ ->
                        val intent = Intent(this, ResultActivity::class.java)
                        intent.putExtra("nama", nama)
                        intent.putExtra("email", email)
                        intent.putExtra("hp", hp)
                        intent.putExtra("gender", gender)
                        intent.putExtra("seminar", seminar)
                        startActivity(intent)
                    }
                    .setNegativeButton("Tidak", null)
                    .show()
            }
        }
    }
}