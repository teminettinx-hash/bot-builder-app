package com.botbuilder.app.ui.broadcast

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import com.botbuilder.app.R
import com.botbuilder.app.ui.BaseNavActivity

class BroadcastActivity : BaseNavActivity() {

    override val screenTitle = "Broadcast"
    override val showBackButton = true
    // No bottom nav — canvas-style sub-screen, back arrow only.

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_broadcast)

        setupToolbar(findViewById(R.id.toolbar))

        val messageInput = findViewById<EditText>(R.id.input_broadcast_message)
        val charCount = findViewById<TextView>(R.id.char_count)

        messageInput.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                charCount.text = "${s?.length ?: 0} characters"
            }
            override fun afterTextChanged(s: Editable?) {}
        })

        findViewById<com.google.android.material.button.MaterialButton>(R.id.btn_send_broadcast)
            .setOnClickListener {
                if (messageInput.text.isNullOrBlank()) {
                    Toast.makeText(this, "Write a message first", Toast.LENGTH_SHORT).show()
                    return@setOnClickListener
                }
                AlertDialog.Builder(this)
                    .setTitle("Ready to send?")
                    .setMessage("128 recipients will receive this broadcast once bot logic is connected.")
                    .setPositiveButton("Send") { _, _ ->
                        Toast.makeText(this, "Queued (connects once core logic is added)", Toast.LENGTH_SHORT).show()
                        messageInput.setText("")
                    }
                    .setNegativeButton("Cancel", null)
                    .show()
            }
    }
}
