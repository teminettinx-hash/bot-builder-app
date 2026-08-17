package com.botbuilder.app.ui.settings

import android.os.Bundle
import android.widget.Toast
import com.botbuilder.app.R
import com.botbuilder.app.ui.BaseNavActivity

class SettingsActivity : BaseNavActivity() {

    override val screenTitle = "Bot Settings"
    override val showBackButton = true
    override val bottomNavTabId = R.id.nav_profile

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_settings)

        setupToolbar(findViewById(R.id.toolbar))
        setupBottomNav(findViewById(R.id.bottom_nav))

        // UI-only for now: no real token verification against Telegram yet —
        // that lands with the core app logic.
        findViewById<com.google.android.material.button.MaterialButton>(R.id.btn_save_verify)
            .setOnClickListener {
                Toast.makeText(this, "Saved locally (connects once core logic is added)", Toast.LENGTH_SHORT).show()
            }

        findViewById<com.google.android.material.button.MaterialButton>(R.id.btn_disconnect)
            .setOnClickListener {
                findViewById<com.google.android.material.textfield.TextInputEditText>(R.id.input_bot_token)
                    .setText("")
                Toast.makeText(this, "Disconnected", Toast.LENGTH_SHORT).show()
            }
    }
}
