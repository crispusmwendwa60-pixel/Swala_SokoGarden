package com.example.swala_sokogarden

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.bumptech.glide.Glide
import com.loopj.android.http.RequestParams

class Payment : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_payment)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
//        Step 1: Retrieve extras data from the intent
        val name = intent.getStringExtra("product_name")
        val cost = intent.getIntExtra("product_cost",0)
        val photo = intent.getStringExtra("product_photo")
        // Step 2: find views by id
        val txtName : TextView = findViewById(R.id.txtProductName)
        val txtCost : TextView = findViewById(R.id.txtProductCost)
        val imgProduct : ImageView = findViewById(R.id.imgProductPayment)
        val btnPay : Button = findViewById(R.id.pay)
        val edtPhone : EditText = findViewById(R.id.phone)
        //Step 3: Update the UI with data
        txtName.text = name
        txtCost.text = "Ksh $cost"
      //step 4:  load the image using glide
        val imageUrl = "https://malombeswala.alwaysdata.net/static/images/$photo"
        Glide.with(this)
            .load(imageUrl)
            .placeholder(R.drawable.ic_launcher_background)
            .into(imgProduct)
       //step 5: setOnClickListener for the button
       btnPay.setOnClickListener {
           //set the endpoint
           val api="http://malombeswala.alwaysdata.net/api/mpesa_payment"
           //retrieve the value of the phone number from Edit Text
           val phone = edtPhone.text.toString().trim()
           //create data object
           val data = RequestParams()
           data.put("amount",cost)//the cost is from the data extracted from the intent
           data.put("phone",phone)//data extracted from edit text
           //access the API helper
           val helper = ApiHelper(this)
           helper.post(api,data)
       }
    }
}