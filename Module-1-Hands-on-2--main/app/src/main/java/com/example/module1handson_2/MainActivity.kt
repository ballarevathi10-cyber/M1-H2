package com.example.module1handson_2

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import androidx.core.content.ContextCompat
import java.util.Locale

class MainActivity : AppCompatActivity() {

    private lateinit var languageBadge: TextView
    private lateinit var deviceLocale: TextView
    private lateinit var welcomeCard: CardView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Initialize views
        languageBadge = findViewById(R.id.languageBadge)
        deviceLocale = findViewById(R.id.deviceLocale)
        welcomeCard = findViewById(R.id.welcomeCard)

        // Set up UI
        setupUI()
        setupLanguageButtons()
        updateCurrentLocaleInfo()
    }

    private fun setupUI() {
        // Update device locale information
        val currentLocale = Locale.getDefault().displayLanguage
        deviceLocale.text = getString(R.string.device_locale, currentLocale)

        // Set up card click animation
        setupCardAnimation()
    }

    private fun setupLanguageButtons() {
        // Find all language buttons
        val btnEnglish: Button = findViewById(R.id.btnEnglish)
        val btnSpanish: Button = findViewById(R.id.btnSpanish)
        val btnFrench: Button = findViewById(R.id.btnFrench)
        val btnGerman: Button = findViewById(R.id.btnGerman)

        // Set click listeners
        btnEnglish.setOnClickListener {
            showLanguageMessage("English")
            highlightSelectedLanguage(btnEnglish)
        }

        btnSpanish.setOnClickListener {
            showLanguageMessage("Spanish")
            highlightSelectedLanguage(btnSpanish)
        }

        btnFrench.setOnClickListener {
            showLanguageMessage("French")
            highlightSelectedLanguage(btnFrench)
        }

        btnGerman.setOnClickListener {
            showLanguageMessage("German")
            highlightSelectedLanguage(btnGerman)
        }
    }

    private fun showLanguageMessage(language: String) {
        val message = when (language) {
            "English" -> "Selected English. For permanent change, please update device language in system settings."
            "Spanish" -> "Seleccionado Español. Para cambio permanente, actualice el idioma del dispositivo en la configuración del sistema."
            "French" -> "Sélectionné Français. Pour un changement permanent, veuillez mettre à jour la langue de l'appareil dans les paramètres système."
            "German" -> "Deutsch ausgewählt. Für eine dauerhafte Änderung aktualisieren Sie bitte die Gerätesprache in den Systemeinstellungen."
            else -> "Language selected: $language"
        }

        Toast.makeText(this, message, Toast.LENGTH_LONG).show()

        // Update language badge text
        languageBadge.text = getString(R.string.current_language)

        // Update badge color based on selected language
        updateBadgeColor(language)
    }

    private fun updateBadgeColor(language: String) {
        val colorResId = when (language) {
            "English" -> R.color.primary
            "Spanish" -> R.color.accent
            "French" -> R.color.language_french
            "German" -> R.color.language_german
            else -> R.color.primary
        }

        // Update badge background color
        languageBadge.setBackgroundColor(ContextCompat.getColor(this, colorResId))
    }

    private fun highlightSelectedLanguage(selectedButton: Button) {
        // Reset all buttons to default
        val btnEnglish: Button = findViewById(R.id.btnEnglish)
        val btnSpanish: Button = findViewById(R.id.btnSpanish)
        val btnFrench: Button = findViewById(R.id.btnFrench)
        val btnGerman: Button = findViewById(R.id.btnGerman)

        val buttons = listOf(btnEnglish, btnSpanish, btnFrench, btnGerman)

        buttons.forEach { button ->
            if (button == selectedButton) {
                // Highlight selected button
                button.backgroundTintList = ContextCompat.getColorStateList(this, R.color.primary)
                button.elevation = 12f
            } else {
                // Reset other buttons
                button.backgroundTintList = ContextCompat.getColorStateList(this, R.color.accent)
                button.elevation = 4f
            }
        }
    }

    private fun updateCurrentLocaleInfo() {
        // Get current device locale
        val locale = Locale.getDefault()
        val displayName = locale.displayName
        val languageCode = locale.language

        // Update UI with current locale info
        deviceLocale.text = getString(R.string.device_locale, displayName)

        // Set initial badge color based on current locale
        val currentLanguage = when (languageCode) {
            "en" -> "English"
            "es" -> "Spanish"
            "fr" -> "French"
            "de" -> "German"
            else -> "English" // default
        }

        updateBadgeColor(currentLanguage)

        // Highlight the button matching current language
        highlightCurrentLanguageButton(currentLanguage)
    }

    private fun highlightCurrentLanguageButton(language: String) {
        val targetButton = when (language) {
            "English" -> findViewById<Button>(R.id.btnEnglish)
            "Spanish" -> findViewById<Button>(R.id.btnSpanish)
            "French" -> findViewById<Button>(R.id.btnFrench)
            "German" -> findViewById<Button>(R.id.btnGerman)
            else -> findViewById<Button>(R.id.btnEnglish)
        }

        highlightSelectedLanguage(targetButton)
    }

    private fun setupCardAnimation() {
        welcomeCard.setOnClickListener {
            // Add subtle animation on card click
            welcomeCard.animate()
                .scaleX(0.98f)
                .scaleY(0.98f)
                .setDuration(100)
                .withEndAction {
                    welcomeCard.animate()
                        .scaleX(1.0f)
                        .scaleY(1.0f)
                        .setDuration(100)
                        .start()
                }
                .start()
        }
    }

    override fun onResume() {
        super.onResume()
        // Refresh locale info when returning to app
        updateCurrentLocaleInfo()
    }
}