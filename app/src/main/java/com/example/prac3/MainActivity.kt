
package com.example.prac3

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.AlarmClock
import android.provider.MediaStore
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // ✅ Find all views
        val urlEditText = findViewById<EditText>(R.id.urlEditText)
        val urlButton = findViewById<Button>(R.id.urlbtn)

        val phoneEditText = findViewById<EditText>(R.id.phoneEditText)
        val callButton = findViewById<Button>(R.id.callbtn)

        val callLogButton = findViewById<Button>(R.id.calllogbtn)
        val galleryButton = findViewById<Button>(R.id.gallerybtn)
        val cameraButton = findViewById<Button>(R.id.camerabtn)
        val alarmButton = findViewById<Button>(R.id.alarmbtn)
        val loginButton = findViewById<Button>(R.id.loginbtn)

        // ✅ Open URL
        urlButton.setOnClickListener {
            val url = urlEditText.text.toString().trim()
            if (url.isNotEmpty()) {
                var finalUrl = url
                if (!url.startsWith("http://") && !url.startsWith("https://")) {
                    finalUrl = "http://$url"
                }
                val intent = Intent(Intent.ACTION_VIEW, Uri.parse(finalUrl))
                startActivity(intent)
            } else {
                Toast.makeText(this, "Please enter a URL", Toast.LENGTH_SHORT).show()
            }
        }

        // ✅ Make a phone call
        callButton.setOnClickListener {
            val phone = phoneEditText.text.toString().trim()
            if (phone.isNotEmpty()) {
                val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:$phone"))
                startActivity(intent)
            } else {
                Toast.makeText(this, "Please enter phone number", Toast.LENGTH_SHORT).show()
            }
        }

        // ✅ Open Call Log
        callLogButton.setOnClickListener {
            val intent = Intent(Intent.ACTION_VIEW)
            intent.type = "vnd.android.cursor.dir/calls"
            startActivity(intent)
        }

        // ✅ Open Gallery
        galleryButton.setOnClickListener {
            val intent = Intent(Intent.ACTION_VIEW, MediaStore.Images.Media.EXTERNAL_CONTENT_URI)
            startActivity(intent)
        }

        // ✅ Open Camera
        cameraButton.setOnClickListener {
            val intent = Intent(MediaStore.ACTION_IMAGE_CAPTURE)
            startActivity(intent)
        }

        // ✅ Set Alarm
        alarmButton.setOnClickListener {
            val intent = Intent(AlarmClock.ACTION_SET_ALARM).apply {
                putExtra(AlarmClock.EXTRA_MESSAGE, "Wake Up!")
                putExtra(AlarmClock.EXTRA_HOUR, 7)
                putExtra(AlarmClock.EXTRA_MINUTES, 30)
            }
            startActivity(intent)
        }

        // ✅ Open Login Page
        loginButton.setOnClickListener {
            val intent = Intent(this, Activity_loginpage::class.java)
            startActivity(intent)
        }
    }
}
