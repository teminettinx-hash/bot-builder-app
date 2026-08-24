package com.botbuilder.app.ui.ai

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.TextView
import android.widget.Toast
import com.botbuilder.app.R
import com.botbuilder.app.ui.BaseNavActivity
import com.google.android.material.button.MaterialButton
import com.google.android.material.slider.Slider
import com.google.android.material.textfield.TextInputEditText
import com.google.android.material.textfield.TextInputLayout

class AiSettingsActivity : BaseNavActivity() {

    override val screenTitle = "AI Settings"
    override val showBackButton = true
    override val bottomNavTabId = R.id.nav_ai

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_ai_settings)

        setupToolbar(findViewById(R.id.toolbar))
        setupBottomNav(findViewById(R.id.bottom_nav))

        // Password-toggle (eye icon) set here in Kotlin rather than via an
        // XML app: attribute — see BaseNavActivity's class comment for why.
        findViewById<TextInputLayout>(R.id.layout_api_key).endIconMode =
            TextInputLayout.END_ICON_PASSWORD_TOGGLE

        setupProviderPicker()

        val tempLabel = findViewById<TextView>(R.id.label_temperature)
        findViewById<Slider>(R.id.slider_temperature).addOnChangeListener { _, value, _ ->
            tempLabel.text = "Creativity (Temperature): ${"%.1f".format(value)}"
        }

        val charCount = findViewById<TextView>(R.id.char_count_prompt)
        findViewById<TextInputEditText>(R.id.input_system_prompt).addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                charCount.text = "${s?.length ?: 0} / 2000 characters"
            }
            override fun afterTextChanged(s: Editable?) {}
        })

        findViewById<MaterialButton>(R.id.btn_save_ai)
            .setOnClickListener {
                Toast.makeText(this, "AI settings saved locally", Toast.LENGTH_SHORT).show()
            }
    }

    private fun setupProviderPicker() {
        val buttons = mapOf(
            R.id.btn_provider_openai to "OpenAI",
            R.id.btn_provider_gemini to "Gemini",
            R.id.btn_provider_anthropic to "Anthropic",
            R.id.btn_provider_openrouter to "OpenRouter"
        )
        val views = buttons.keys.map { findViewById<MaterialButton>(it) }
        views.forEach { button ->
            button.setOnClickListener {
                views.forEach { it.setBackgroundColor(android.graphics.Color.TRANSPARENT) }
                selectProviderButton(views, button)
            }
        }
        // Gemini selected by default, matching the design.
        selectProviderButton(views, findViewById(R.id.btn_provider_gemini))
    }

    private fun selectProviderButton(all: List<MaterialButton>, selected: MaterialButton) {
        all.forEach { it.strokeWidth = resources.getDimensionPixelSize(R.dimen.radius_default) }
        // Swap styles by toggling icon/background presence: filled = selected, outlined = not.
        all.forEach { btn ->
            val isSelected = btn === selected
            btn.backgroundTintList = if (isSelected) {
                android.content.res.ColorStateList.valueOf(
                    androidx.core.content.ContextCompat.getColor(this, R.color.primary)
                )
            } else {
                android.content.res.ColorStateList.valueOf(android.graphics.Color.TRANSPARENT)
            }
            btn.setTextColor(
                if (isSelected) androidx.core.content.ContextCompat.getColor(this, R.color.on_primary)
                else androidx.core.content.ContextCompat.getColor(this, R.color.primary)
            )
        }
    }
}
