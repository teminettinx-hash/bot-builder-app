package com.botbuilder.app.ui

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.core.graphics.ColorUtils
import com.botbuilder.app.R
import com.botbuilder.app.ui.ai.AiSettingsActivity
import com.botbuilder.app.ui.broadcast.BroadcastActivity
import com.botbuilder.app.ui.commands.BotCommandsActivity
import com.botbuilder.app.ui.files.FileLinksActivity
import com.botbuilder.app.ui.plans.PlansActivity
import com.botbuilder.app.ui.replies.AutoRepliesActivity

class MainActivity : BaseNavActivity() {

    override val screenTitle = "Bot Builder"
    override val bottomNavTabId = R.id.nav_dashboard

    /** Matches the original design's primary/secondary/tertiary icon-badge color rotation. */
    private enum class BadgeColor { PRIMARY, SECONDARY, TERTIARY }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        setupToolbar(findViewById(R.id.toolbar))
        setupBottomNav(findViewById(R.id.bottom_nav))

        bindNavCard(R.id.card_auto_replies, R.drawable.ic_reply, BadgeColor.PRIMARY, "Auto Replies") {
            startActivity(Intent(this, AutoRepliesActivity::class.java))
        }
        bindNavCard(R.id.card_bot_commands, R.drawable.ic_code, BadgeColor.SECONDARY, "Bot Commands") {
            startActivity(Intent(this, BotCommandsActivity::class.java))
        }
        bindNavCard(R.id.card_file_links, R.drawable.ic_link, BadgeColor.TERTIARY, "File Links") {
            startActivity(Intent(this, FileLinksActivity::class.java))
        }
        bindNavCard(R.id.card_ai_settings, R.drawable.ic_star, BadgeColor.PRIMARY, "AI Settings") {
            startActivity(Intent(this, AiSettingsActivity::class.java))
        }
        bindNavCard(R.id.card_broadcast, R.drawable.ic_send, BadgeColor.SECONDARY, "Broadcast") {
            startActivity(Intent(this, BroadcastActivity::class.java))
        }
        bindNavCard(R.id.card_plans, R.drawable.ic_analytics, BadgeColor.TERTIARY, "Plans & Usage") {
            startActivity(Intent(this, PlansActivity::class.java))
        }

        // Cosmetic only — no real bot connection yet, just swaps the two buttons'
        // enabled state and the status row, exactly like the previous UI-only build.
        val startBtn = findViewById<com.google.android.material.button.MaterialButton>(R.id.btn_start)
        val stopBtn = findViewById<com.google.android.material.button.MaterialButton>(R.id.btn_stop)
        val statusText = findViewById<TextView>(R.id.status_text)

        startBtn.setOnClickListener {
            startBtn.isEnabled = false
            stopBtn.isEnabled = true
            statusText.text = "Running, listening for messages"
        }
        stopBtn.setOnClickListener {
            stopBtn.isEnabled = false
            startBtn.isEnabled = true
            statusText.text = "Bot is currently stopped"
        }
    }

    private fun bindNavCard(
        cardRootId: Int,
        iconRes: Int,
        badgeColor: BadgeColor,
        label: String,
        onClick: () -> Unit
    ) {
        val root = findViewById<android.view.View>(cardRootId)
        val icon = root.findViewById<ImageView>(R.id.nav_card_icon)
        val color = resolveBadgeColor(badgeColor)

        icon.setImageResource(iconRes)
        icon.setColorFilter(color)
        // Rounded-square badge behind the icon, tinted to ~12% of the theme
        // color — matches the original design's "bg-primary/10" style badges.
        icon.background?.mutate()?.setTint(ColorUtils.setAlphaComponent(color, 31))

        root.findViewById<TextView>(R.id.nav_card_label).text = label
        root.setOnClickListener { onClick() }
    }

    private fun resolveBadgeColor(badgeColor: BadgeColor): Int {
        val colorRes = when (badgeColor) {
            BadgeColor.PRIMARY -> R.color.primary
            BadgeColor.SECONDARY -> R.color.secondary
            BadgeColor.TERTIARY -> R.color.tertiary
        }
        return androidx.core.content.ContextCompat.getColor(this, colorRes)
    }
}
