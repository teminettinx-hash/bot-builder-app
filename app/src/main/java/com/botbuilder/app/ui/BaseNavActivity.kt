package com.botbuilder.app.ui

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.botbuilder.app.ui.ai.AiSettingsActivity
import com.botbuilder.app.ui.profile.ProfileActivity
import com.botbuilder.app.ui.replies.AutoRepliesActivity

/**
 * Shared behavior for every screen: wires the top toolbar (title + optional
 * back button) and, on screens that have one, the bottom tab bar.
 *
 * This is UI-only: no data, no network calls, no bot logic. It just moves
 * between screens exactly like the original HTML mockups did.
 */
abstract class BaseNavActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: android.os.Bundle?) {
        // Apply the saved theme preference (set from the Profile screen) before
        // the content view inflates, so every screen respects it consistently.
        val prefs = getSharedPreferences("bot_builder_prefs", MODE_PRIVATE)
        val savedMode = prefs.getInt(
            "theme_mode",
            androidx.appcompat.app.AppCompatDelegate.MODE_NIGHT_FOLLOW_SYSTEM
        )
        if (androidx.appcompat.app.AppCompatDelegate.getDefaultNightMode() != savedMode) {
            androidx.appcompat.app.AppCompatDelegate.setDefaultNightMode(savedMode)
        }
        super.onCreate(savedInstanceState)
    }

    /** Which bottom-nav tab (if any) corresponds to this screen. Null = no bottom nav shown. */
    protected open val bottomNavTabId: Int? = null

    /** Toolbar title for this screen. */
    protected abstract val screenTitle: String

    /** True to show a back arrow instead of the app logo/title-only header. */
    protected open val showBackButton: Boolean = false

    protected fun setupToolbar(toolbar: Toolbar) {
        setSupportActionBar(toolbar)
        supportActionBar?.title = screenTitle
        if (showBackButton) {
            toolbar.setNavigationIcon(com.botbuilder.app.R.drawable.ic_back)
            toolbar.setNavigationOnClickListener { onBackPressedDispatcher.onBackPressed() }
        }
    }

    protected fun setupBottomNav(bottomNav: BottomNavigationView) {
        val current = bottomNavTabId ?: return
        bottomNav.selectedItemId = current
        bottomNav.setOnItemSelectedListener { item ->
            if (item.itemId == current) {
                true
            } else {
                navigateFromBottomNav(item.itemId)
                true
            }
        }
    }

    private fun navigateFromBottomNav(itemId: Int) {
        val target: Class<*> = when (itemId) {
            com.botbuilder.app.R.id.nav_dashboard -> MainActivity::class.java
            com.botbuilder.app.R.id.nav_replies -> AutoRepliesActivity::class.java
            com.botbuilder.app.R.id.nav_ai -> AiSettingsActivity::class.java
            com.botbuilder.app.R.id.nav_profile -> ProfileActivity::class.java
            else -> return
        }
        startActivity(Intent(this, target))
        overridePendingTransition(0, 0)
        finish()
    }
}
