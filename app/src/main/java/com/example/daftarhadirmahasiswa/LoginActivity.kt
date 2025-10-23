package com.example.daftarhadirmahasiswa

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class LoginActivity : AppCompatActivity(), View.OnClickListener{



    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_login)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val editEmailAddress: EditText = findViewById<EditText>(R.id.editEmailAddress)
        val editPassword: EditText = findViewById<EditText>(R.id.TextView)
        val buttonLogin = findViewById<Button>(R.id.buttonLogin)

        //buttonLogin.setOnClickListener (this)


        val email :String = editEmailAddress.text.toString()
        val password :String = editPassword.text.toString()
        val button :Button = findViewById(R.id.buttonLogin)
        buttonLogin.setOnClickListener {
            val email = editEmailAddress.text.toString()
            val password = editPassword.text.toString()
                val intentTomain = Intent(this, MainActivity::class.java)
                intentTomain.putExtra("email", email)
                intentTomain.putExtra("password", password)
                startActivity(intentTomain)
        }
    }
    override fun onClick(v: View?) {
        Toast.makeText(this, "Button clicked", Toast.LENGTH_SHORT).show()
    }
}