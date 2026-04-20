package com.example.swala_sokogarden

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.speech.RecognizerIntent
import android.speech.tts.TextToSpeech
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import java.util.Locale

class AboutUs : AppCompatActivity() {
    //create a variable to use later
    lateinit var tts: TextToSpeech
    lateinit var speechText: TextView


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_about_us)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val aboutText = findViewById<TextView>(R.id.txtAboutUs)
        val listen = findViewById<Button>(R.id.btnListen)
        val speech = findViewById<TextView>(R.id.txtYourSpeech)
        val speak = findViewById<Button>(R.id.btnSpeak)

        speechText = speech

        speak.setOnClickListener {
            speakNow()
        }

    //create a tts object
        tts= TextToSpeech(this){
            //check if tt is available
            if (it == TextToSpeech.SUCCESS) {
                tts.language = Locale.US
            }
        }//end
        listen.setOnClickListener {
            //get the text from TextView
            val text= aboutText.text.toString()
            //
            tts.speak(text, TextToSpeech.QUEUE_FLUSH,null,null)

        }
    }

    override fun onDestroy() {
        tts.stop()
        tts.shutdown()
        super.onDestroy()
    }//end
    private fun speakNow() {
        val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH)
        intent.putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
        intent.putExtra(RecognizerIntent.EXTRA_LANGUAGE, Locale.getDefault())
        intent.putExtra(RecognizerIntent.EXTRA_PROMPT, "Speak now...")

        try {
            startActivityForResult(intent, 100)
        } catch (e: Exception) {
            Toast.makeText(this, "Speech recognition not supported", Toast.LENGTH_SHORT).show()
        }
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)

        if (requestCode == 100 && resultCode == Activity.RESULT_OK && data != null) {
            val result = data.getStringArrayListExtra(RecognizerIntent.EXTRA_RESULTS)
            speechText.text = result?.get(0) ?: "Couldn't recognize speech"
        }
    }
}