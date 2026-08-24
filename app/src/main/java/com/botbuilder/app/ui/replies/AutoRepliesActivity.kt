package com.botbuilder.app.ui.replies

import android.os.Bundle
import android.view.View
import android.widget.ArrayAdapter
import android.widget.AutoCompleteTextView
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import com.botbuilder.app.R
import com.botbuilder.app.ui.BaseNavActivity
import com.google.android.material.switchmaterial.SwitchMaterial
import com.google.android.material.textfield.TextInputEditText
import com.google.android.material.textfield.TextInputLayout

data class ReplyRule(val matchType: String, val title: String, val keywords: List<String>, val answer: String)

class AutoRepliesActivity : BaseNavActivity() {

    override val screenTitle = "Auto Replies"
    override val showBackButton = true
    override val bottomNavTabId = R.id.nav_replies

    private val replies = listOf(
        ReplyRule("Exact Match", "Welcome Message", listOf("hello", "hi", "hey"),
            "Welcome to our bot! How can I help you today? Check out our services or type 'help' for options."),
        ReplyRule("Contains", "Pricing Inquiry", listOf("price", "cost", "subscription"),
            "Our plans start at \$19/mo. You can find the full breakdown at our website/pricing page."),
        ReplyRule("Starts With", "Support Ticket", listOf("help", "issue"),
            "I'm sorry you're having trouble. I've notified a human agent to join this chat shortly.")
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_auto_replies)

        setupToolbar(findViewById(R.id.toolbar))
        setupBottomNav(findViewById(R.id.bottom_nav))

        bindReplyCard(R.id.card_reply_1, replies[0])
        bindReplyCard(R.id.card_reply_2, replies[1])
        bindReplyCard(R.id.card_reply_3, replies[2])

        findViewById<com.google.android.material.floatingactionbutton.FloatingActionButton>(R.id.fab_add)
            .setOnClickListener { showEditDialog() }
    }

    private fun bindReplyCard(rootId: Int, rule: ReplyRule) {
        val root = findViewById<View>(rootId)
        root.findViewById<TextView>(R.id.reply_match_type).text = rule.matchType
        root.findViewById<TextView>(R.id.reply_title).text = rule.title
        root.findViewById<TextView>(R.id.reply_answer_preview).text = "\u201C${rule.answer}\u201D"

        val chipRow = root.findViewById<LinearLayout>(R.id.reply_keywords)
        chipRow.removeAllViews()
        rule.keywords.forEach { keyword ->
            val chip = TextView(this).apply {
                text = keyword
                setTextAppearance(R.style.Text_LabelSm)
                setBackgroundResource(R.drawable.bg_pill_outline)
                setPadding(24, 8, 24, 8)
                val params = LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.WRAP_CONTENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
                )
                params.marginEnd = 12
                layoutParams = params
            }
            chipRow.addView(chip)
        }

        root.findViewById<android.widget.ImageButton>(R.id.reply_menu).setOnClickListener {
            Toast.makeText(this, "Edit/Delete options coming with core app logic", Toast.LENGTH_SHORT).show()
        }
    }

    private fun showEditDialog() {
        val padding = (16 * resources.displayMetrics.density).toInt()
        val container = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(padding, padding / 2, padding, 0)
        }

        val labelInput = TextInputEditText(this).apply { hint = "Label" }
        val keywordsInput = TextInputEditText(this).apply { hint = "Keywords (comma separated)" }

        val matchTypeLayout = TextInputLayout(this)
        matchTypeLayout.boxBackgroundMode = TextInputLayout.BOX_BACKGROUND_OUTLINE
        val matchTypeDropdown = AutoCompleteTextView(this).apply {
            setAdapter(ArrayAdapter(
                this@AutoRepliesActivity, android.R.layout.simple_list_item_1,
                listOf("Exact Match", "Contains", "Starts With", "Ends With")
            ))
            setText("Exact Match", false)
            inputType = 0
        }
        matchTypeLayout.hint = "Match Type"
        matchTypeLayout.addView(matchTypeDropdown)

        val caseSensitiveRow = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = android.view.Gravity.CENTER_VERTICAL
            setPadding(0, padding / 2, 0, padding / 2)
        }
        val caseSensitiveLabel = TextView(this).apply {
            text = "Case-sensitive"
            layoutParams = LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f)
        }
        val caseSensitiveSwitch = SwitchMaterial(this)
        caseSensitiveRow.addView(caseSensitiveLabel)
        caseSensitiveRow.addView(caseSensitiveSwitch)

        val answerInput = TextInputEditText(this).apply {
            hint = "Answer"
            minLines = 3
            gravity = android.view.Gravity.TOP
        }

        container.addView(labelInput)
        container.addView(keywordsInput)
        container.addView(matchTypeLayout)
        container.addView(caseSensitiveRow)
        container.addView(answerInput)

        AlertDialog.Builder(this)
            .setTitle("Edit Auto Reply")
            .setView(container)
            .setPositiveButton("Save Reply") { _, _ ->
                Toast.makeText(this, "Saved locally (persists once core logic is added)", Toast.LENGTH_SHORT).show()
            }
            .setNegativeButton("Cancel", null)
            .show()
    }
}
