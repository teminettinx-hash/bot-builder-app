package com.botbuilder.app.ui.profile

import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatDelegate
import androidx.core.content.ContextCompat
import com.botbuilder.app.R
import com.botbuilder.app.ui.BaseNavActivity
import com.botbuilder.app.ui.settings.SettingsActivity

class ProfileActivity : BaseNavActivity() {

    override val screenTitle = "Profile"
    override val bottomNavTabId = R.id.nav_profile

    private lateinit var prefs: SharedPreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)
        prefs = getSharedPreferences("bot_builder_prefs", MODE_PRIVATE)

        setupToolbar(findViewById(R.id.toolbar))
        setupBottomNav(findViewById(R.id.bottom_nav))

        val primary = ContextCompat.getColor(this, R.color.primary)
        val secondary = ContextCompat.getColor(this, R.color.secondary)

        // Account Settings section — icons tinted primary, matching the original design.
        bindRow(R.id.row_bot_settings, R.drawable.ic_settings, primary, "Bot Settings", null) {
            startActivity(Intent(this, SettingsActivity::class.java))
        }
        bindRow(R.id.row_notifications, R.drawable.ic_notifications, primary, "Notification Preferences", null) {
            Toast.makeText(this, "Coming with the core app logic", Toast.LENGTH_SHORT).show()
        }
        bindRow(R.id.row_export, R.drawable.ic_download, primary, "Export My Data", null) {
            Toast.makeText(this, "Nothing to export yet — UI-only build", Toast.LENGTH_SHORT).show()
        }
        bindRow(R.id.row_theme, R.drawable.ic_light_mode, primary, "App Theme", currentThemeLabel()) {
            toggleTheme()
        }

        // Support section — icons tinted secondary, matching the original design.
        bindRow(R.id.row_help, R.drawable.ic_help, secondary, "Help & FAQ", null) {
            Toast.makeText(this, "Coming soon", Toast.LENGTH_SHORT).show()
        }
        bindRow(R.id.row_contact, R.drawable.ic_mail, secondary, "Contact Support", null) {
            Toast.makeText(this, "Coming soon", Toast.LENGTH_SHORT).show()
        }
        bindRow(R.id.row_rate, R.drawable.ic_star, secondary, "Rate Bot Builder", null) {
            Toast.makeText(this, "Thanks! Ratings open once published", Toast.LENGTH_SHORT).show()
        }

        findViewById<TextView>(R.id.link_privacy).setOnClickListener {
            Toast.makeText(this, "Coming soon", Toast.LENGTH_SHORT).show()
        }
        findViewById<TextView>(R.id.link_terms).setOnClickListener {
            Toast.makeText(this, "Coming soon", Toast.LENGTH_SHORT).show()
        }
        findViewById<com.google.android.material.button.MaterialButton>(R.id.btn_logout).setOnClickListener {
            Toast.makeText(this, "Log out connects once core app logic is added", Toast.LENGTH_SHORT).show()
        }
    }

    private fun bindRow(rootId: Int, iconRes: Int, tint: Int, label: String, value: String?, onClick: () -> Unit) {
        val root = findViewById<View>(rootId)
        val icon = root.findViewById<ImageView>(R.id.row_icon)
        icon.setImageResource(iconRes)
        icon.setColorFilter(tint)
        root.findViewById<TextView>(R.id.row_label).text = label
        root.findViewById<TextView>(R.id.row_value).text = value ?: ""
        root.setOnClickListener { onClick() }
    }

    private fun currentThemeLabel(): String = when (prefs.getInt("theme_mode", AppCompatDelegate.MODE_NIGHT_FOLLOW_SYSTEM)) {
        AppCompatDelegate.MODE_NIGHT_YES -> "Dark"
        AppCompatDelegate.MODE_NIGHT_NO -> "Light"
        else -> "System"
    }

    private fun toggleTheme() {
        val next = when (prefs.getInt("theme_mode", AppCompatDelegate.MODE_NIGHT_FOLLOW_SYSTEM)) {
            AppCompatDelegate.MODE_NIGHT_FOLLOW_SYSTEM -> AppCompatDelegate.MODE_NIGHT_NO
            AppCompatDelegate.MODE_NIGHT_NO -> AppCompatDelegate.MODE_NIGHT_YES
            else -> AppCompatDelegate.MODE_NIGHT_FOLLOW_SYSTEM
        }
        prefs.edit().putInt("theme_mode", next).apply()
        AppCompatDelegate.setDefaultNightMode(next)
        recreate()
    }
}
