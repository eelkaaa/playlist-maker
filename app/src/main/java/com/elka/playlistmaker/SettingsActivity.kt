package com.elka.playlistmaker

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.View
import android.widget.ImageButton
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.net.toUri

class SettingsActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_settings)

        val screenLayout = findViewById<View>(R.id.main)
        val indentLeft = screenLayout.paddingLeft
        val indentTop = screenLayout.paddingTop
        val indentRight = screenLayout.paddingRight
        val indentBottom = screenLayout.paddingBottom

        ViewCompat.setOnApplyWindowInsetsListener(screenLayout) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left + indentLeft, systemBars.top + indentTop, systemBars.right + indentRight, systemBars.bottom + indentBottom)
            insets
        }

        val buttonBack = findViewById<ImageButton>(R.id.button_back)
        val buttonUserAgreement = findViewById<TextView>(R.id.button_user_agreement)
        val buttonShare = findViewById<TextView>(R.id.button_share)
        val buttonSupport = findViewById<TextView>(R.id.button_support)

        buttonBack.setOnClickListener {
            finish()
        }

        buttonShare.setOnClickListener {
            val shareTitle = getString(R.string.share_app)
            val url = getString(R.string.url_share)
            val intent = Intent(Intent.ACTION_SEND)
            intent.type = "text/plain"
            intent.putExtra(Intent.EXTRA_TEXT, url)
            startActivity(Intent.createChooser(intent, shareTitle))
        }

        buttonSupport.setOnClickListener {
            val email = getString(R.string.email_support)
            val subject = getString(R.string.subject_support)
            val body = getString(R.string.body_support)
            val intent = Intent(Intent.ACTION_SENDTO)
            intent.data = "mailto:".toUri()
            intent.putExtra(Intent.EXTRA_EMAIL, arrayOf(email))
            intent.putExtra(Intent.EXTRA_SUBJECT, subject)
            intent.putExtra(Intent.EXTRA_TEXT, body)
            startActivity(intent)
        }

        buttonUserAgreement.setOnClickListener {
            val url = getString(R.string.url_user_agreement)
            val intent = Intent(Intent.ACTION_VIEW, url.toUri())
            startActivity(intent)
        }
    }
}