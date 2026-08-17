package com.botbuilder.app.ui

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.android.material.navigation.NavigationBarView
import com.botbuilder.app.R
import com.botbuilder.app.ui.ai.AiSettingsActivity
import com.botbuilder.app.ui.profile.ProfileActivity
import com.botbuilder.app.ui.replies.AutoRepliesActivity

/**
 * Shared behavior for every screen: wires the top toolbar (title + optional
 * back button) and, on screens that have one, the bottom tab bar.
 *
 * Toolbar/BottomNav styling (title color, icon tint, menu, etc.) is set
 * programmatically here rather than via XML `app:` attributes. This project
 * hit a persistent AAPT2 resource-linking bug where every custom `app:`
 * attribute from the Material library failed to resolve at build time, even
 * though the library's classes always compiled and worked fine — moving
 * these calls into Kotlin sidesteps that entirely, since it only needs the
 * library's compiled classes, not XML attribute linking.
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

    protected fun setupToolbar(toolbar: MaterialToolbar) {
        setSupportActionBar(toolbar)
        supportActionBar?.title = screenTitle
        supportActionBar?.setDisplayShowTitleEnabled(true)

        val onSurfaceColor = resolveThemeColor(android.R.attr.textColorPrimary)
        toolbar.setTitleTextColor(onSurfaceColor)
        toolbar.setTitleTextAppearance(this, R.style.Text_TitleLg)

        if (showBackButton) {
            val backIcon = ContextCompat.getDrawable(this, R.drawable.ic_back)
            backIcon?.setTint(onSurfaceColor)
            toolbar.navigationIcon = backIcon
            toolbar.setNavigationOnClickListener { onBackPressedDispatcher.onBackPressed() }
        }
    }

    protected fun setupBottomNav(bottomNav: BottomNavigationView) {
        bottomNav.inflateMenu(R.menu.bottom_nav_menu)
        val tint = ContextCompat.getColorStateList(this, R.color.bottom_nav_item_color)
        bottomNav.itemIconTintList = tint
        bottomNav.itemTextColor = tint
        bottomNav.labelVisibilityMode = NavigationBarView.LABEL_VISIBILITY_LABELED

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

    private fun resolveThemeColor(attr: Int): Int {
        val typedValue = android.util.TypedValue()
        theme.resolveAttribute(attr, typedValue, true)
        return typedValue.data
    }

    private fun navigateFromBottomNav(itemId: Int) {
        val target: Class<*> = when (itemId) {
            R.id.nav_dashboard -> MainActivity::class.java
            R.id.nav_replies -> AutoRepliesActivity::class.java
            R.id.nav_ai -> AiSettingsActivity::class.java
            R.id.nav_profile -> ProfileActivity::class.java
            else -> return
        }
        startActivity(Intent(this, target))
        overridePendingTransition(0, 0)
        finish()
    }
}
