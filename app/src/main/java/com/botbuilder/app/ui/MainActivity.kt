package com.botbuilder.app.ui

import android.content.Intent
import android.os.Bundle
import com.google.android.material.bottomnavigation.BottomNavigationView
import androidx.appcompat.widget.Toolbar
import com.botbuilder.app.R
import com.botbuilder.app.ui.ai.AiSettingsActivity
import com.botbuilder.app.ui.broadcast.BroadcastActivity
import com.botbuilder.app.ui.commands.BotCommandsActivity
import com.botbuilder.app.ui.files.FileLinksActivity
import com.botbuilder.app.ui.plans.PlansActivity
import com.botbuilder.app.ui.replies.AutoRepliesActivity
import com.botbuilder.app.ui.settings.SettingsActivity

class MainActivity : BaseNavActivity() {

    override val screenTitle = "Bot Builder"
    override val bottomNavTabId = R.id.nav_dashboard

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        setupToolbar(findViewById(R.id.toolbar))
        setupBottomNav(findViewById(R.id.bottom_nav))

        bindNavCard(R.id.card_auto_replies, "💬", "Auto Replies") {
            startActivity(Intent(this, AutoRepliesActivity::class.java))
        }
        bindNavCard(R.id.card_bot_commands, "⌘", "Bot Commands") {
            startActivity(Intent(this, BotCommandsActivity::class.java))
        }
        bindNavCard(R.id.card_ai_settings, "✨", "AI Settings") {
            startActivity(Intent(this, AiSettingsActivity::class.java))
        }
        bindNavCard(R.id.card_bot_settings, "⚙️", "Bot Settings") {
            startActivity(Intent(this, SettingsActivity::class.java))
        }
        bindNavCard(R.id.card_broadcast, "📢", "Broadcast") {
            startActivity(Intent(this, BroadcastActivity::class.java))
        }
        bindNavCard(R.id.card_plans, "⭐", "Plans & Usage") {
            startActivity(Intent(this, PlansActivity::class.java))
        }
        bindNavCard(R.id.card_file_links, "🔗", "File Links") {
            startActivity(Intent(this, FileLinksActivity::class.java))
        }

        // Cosmetic only — no real bot connection yet, just swaps the two buttons'
        // enabled state and the status row, exactly like the previous UI-only build.
        val startBtn = findViewById<com.google.android.material.button.MaterialButton>(R.id.btn_start)
        val stopBtn = findViewById<com.google.android.material.button.MaterialButton>(R.id.btn_stop)
        val statusText = findViewById<android.widget.TextView>(R.id.status_text)

        startBtn.setOnClickListener {
            startBtn.isEnabled = false
            stopBtn.isEnabled = true
            statusText.text = "Bot is running"
        }
        stopBtn.setOnClickListener {
            stopBtn.isEnabled = false
            startBtn.isEnabled = true
            statusText.text = "Bot is currently stopped"
        }
    }

    private fun bindNavCard(cardRootId: Int, emoji: String, label: String, onClick: () -> Unit) {
        val root = findViewById<android.view.View>(cardRootId)
        root.findViewById<android.widget.TextView>(R.id.nav_card_icon).text = emoji
        root.findViewById<android.widget.TextView>(R.id.nav_card_label).text = label
        root.setOnClickListener { onClick() }
    }
}
