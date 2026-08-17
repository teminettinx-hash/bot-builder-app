package com.botbuilder.app.ui.ai

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.AutoCompleteTextView
import android.widget.TextView
import android.widget.Toast
import com.botbuilder.app.R
import com.botbuilder.app.ui.BaseNavActivity
import com.google.android.material.slider.Slider

class AiSettingsActivity : BaseNavActivity() {

    override val screenTitle = "AI Settings"
    override val showBackButton = true
    override val bottomNavTabId = R.id.nav_ai

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_ai_settings)

        setupToolbar(findViewById(R.id.toolbar))
        setupBottomNav(findViewById(R.id.bottom_nav))

        val providers = listOf("OpenAI", "Gemini", "Anthropic", "OpenRouter", "Custom")
        val dropdown = findViewById<AutoCompleteTextView>(R.id.dropdown_provider)
        dropdown.setAdapter(ArrayAdapter(this, android.R.layout.simple_list_item_1, providers))
        dropdown.setText("Gemini", false)

        val tempLabel = findViewById<TextView>(R.id.label_temperature)
        findViewById<Slider>(R.id.slider_temperature).addOnChangeListener { _, value, _ ->
            tempLabel.text = "Temperature: ${"%.1f".format(value)}"
        }

        findViewById<com.google.android.material.button.MaterialButton>(R.id.btn_save_ai)
            .setOnClickListener {
                Toast.makeText(this, "AI settings saved locally", Toast.LENGTH_SHORT).show()
            }
    }
}
