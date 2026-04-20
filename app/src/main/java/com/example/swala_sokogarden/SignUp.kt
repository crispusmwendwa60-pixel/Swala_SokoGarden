package com.example.swala_sokogarden

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.loopj.android.http.RequestParams

class SignUp : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_sign_up)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        //find the viewws
    val username= findViewById<EditText>(R.id.username)
        val email=findViewById<EditText>(R.id.email)
        val password = findViewById<EditText>(R.id.password)
        val phone=findViewById<EditText>(R.id.phone)
        val signup= findViewById<Button>(R.id.sign_up)
        val signin=findViewById<TextView>(R.id.sign_in)

        //
        signin.setOnClickListener {
            val intent= Intent(applicationContext, SignIn::class.java )
            startActivity(intent)
        }
        signup.setOnClickListener {
            //we create an end point
             val api = "http://malombeswala.alwaysdata.net/api/signup"
            //txt from edittxt
            val data = RequestParams()
            data.put("username",username.text.toString())
            data.put("password",password.text.toString())
            data.put("email",email.text.toString())
            data.put("phone",phone.text.toString())
            //access api helper
            val apiHelper= ApiHelper(this)
            //send the api
            apiHelper.post(api,data)
        }
    }
}