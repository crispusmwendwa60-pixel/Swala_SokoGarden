package com.example.swala_sokogarden

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ProgressBar
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        //find the recycler view and progress bar by their IDs
        val recyclerView= findViewById<RecyclerView>(R.id.recyclerview)
        val progressbar = findViewById<ProgressBar>(R.id.progressbar)
        //define the url
        val url= "https://malombeswala.alwaysdata.net/api/get_product_details"
            //access API helper
        val helper = ApiHelper(this)
        //we are going to use the load product function in API helper and we pass three arguments, url(endpoint), recycler view and progress bar
        helper.loadProducts(url,recyclerView,progressbar)
        //
        val signIn= findViewById<Button>(R.id.sign_in)
        val signUp=findViewById<Button>(R.id.sign_up)
        val aboutUs = findViewById<Button>(R.id.about_us)
        //
        signIn.setOnClickListener{
            val intent= Intent(applicationContext,SignIn::class.java)
            startActivity(intent)
        }
        //
        signUp.setOnClickListener {
            val intent = Intent(applicationContext,SignUp::class.java)
            startActivity(intent)
        }
        //
        aboutUs.setOnClickListener {
            val intent = Intent(applicationContext, AboutUs::class.java)
            startActivity(intent)
        }

    }
}