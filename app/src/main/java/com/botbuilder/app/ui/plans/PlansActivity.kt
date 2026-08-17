package com.botbuilder.app.ui.plans

import android.os.Bundle
import android.widget.Toast
import com.botbuilder.app.R
import com.botbuilder.app.ui.BaseNavActivity

class PlansActivity : BaseNavActivity() {

    override val screenTitle = "Plans & Usage"
    override val showBackButton = true
    override val bottomNavTabId = R.id.nav_profile

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_plans)

        setupToolbar(findViewById(R.id.toolbar))
        setupBottomNav(findViewById(R.id.bottom_nav))

        val monthlyBtn = findViewById<com.google.android.material.button.MaterialButton>(R.id.btn_monthly)
        val yearlyBtn = findViewById<com.google.android.material.button.MaterialButton>(R.id.btn_yearly)

        monthlyBtn.isEnabled = false
        monthlyBtn.setOnClickListener {
            monthlyBtn.isEnabled = false
            yearlyBtn.isEnabled = true
        }
        yearlyBtn.setOnClickListener {
            yearlyBtn.isEnabled = false
            monthlyBtn.isEnabled = true
        }

        // Real purchases need Play Billing wired in with the core app logic.
        findViewById<com.google.android.material.button.MaterialButton>(R.id.btn_upgrade_pro)
            .setOnClickListener {
                Toast.makeText(this, "Billing connects once core app logic is added", Toast.LENGTH_SHORT).show()
            }
        findViewById<com.google.android.material.button.MaterialButton>(R.id.btn_upgrade_max)
            .setOnClickListener {
                Toast.makeText(this, "Billing connects once core app logic is added", Toast.LENGTH_SHORT).show()
            }
    }
}
