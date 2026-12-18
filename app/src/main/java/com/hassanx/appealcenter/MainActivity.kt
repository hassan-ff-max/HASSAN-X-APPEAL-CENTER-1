
package com.hassanx.appealcenter

import android.app.Activity
import android.os.Bundle
import android.content.Intent
import android.graphics.Color
import android.graphics.Typeface
import android.net.Uri
import android.view.Gravity
import android.view.View
import android.widget.*
import android.text.InputType

data class AppealPlatform(
    val name: String,
    val supportUrl: String,
    val subject: String,
    val message: String
)

class MainActivity : Activity() {

    private val gold = Color.rgb(229, 185, 92)
    private val dark = Color.rgb(9, 10, 13)
    private val cardColor = Color.rgb(25, 27, 33)
    private val white = Color.WHITE

    private lateinit var root: LinearLayout
    private lateinit var searchInput: EditText
    private lateinit var appealText: EditText
    private lateinit var platformTitle: TextView
    private lateinit var historyText: TextView
    private lateinit var favoriteButton: Button

    private var selectedIndex = 0
    private val favorites = mutableSetOf<String>()
    private val history = mutableListOf<String>()

    private val platforms = listOf(
        AppealPlatform("WhatsApp",
            "https://www.whatsapp.com/contact/",
            "Request for WhatsApp account review",
            "Hello WhatsApp Support Team,\n\nI would like to request a review of my WhatsApp account. I believe there may have been a mistake or misunderstanding.\n\nPlease review my account and let me know if any further information is required.\n\nThank you."),
        AppealPlatform("Telegram",
            "https://telegram.org/support",
            "Telegram account review request",
            "Hello Telegram Support,\n\nI kindly request a review of my account restriction. Please check my account and guide me about the next steps.\n\nThank you."),
        AppealPlatform("Instagram",
            "https://help.instagram.com/",
            "Instagram account review request",
            "Hello Instagram Support,\n\nI would like to request a review of my account. Please review the situation and let me know the appropriate steps to resolve it.\n\nThank you."),
        AppealPlatform("Facebook",
            "https://www.facebook.com/help/",
            "Facebook account review request",
            "Hello Facebook Support,\n\nPlease review my account status. I would appreciate guidance on resolving this issue through the official process.\n\nThank you."),
        AppealPlatform("TikTok",
            "https://support.tiktok.com/",
            "TikTok account appeal request",
            "Hello TikTok Support,\n\nI respectfully request a review of my account. Please check the issue and provide guidance on the official appeal process.\n\nThank you."),
        AppealPlatform("Google / Gmail",
            "https://support.google.com/accounts/",
            "Google account review request",
            "Hello Google Support,\n\nI am requesting assistance with my Google account issue. Please guide me through the official account recovery or review process.\n\nThank you."),
        AppealPlatform("Snapchat",
            "https://help.snapchat.com/",
            "Snapchat account review request",
            "Hello Snapchat Support,\n\nPlease review my account status and guide me through the appropriate official appeal process.\n\nThank you."),
        AppealPlatform("Discord",
            "https://support.discord.com/",
            "Discord account appeal request",
            "Hello Discord Support,\n\nI kindly request a review of my account status. Please let me know the appropriate steps to resolve this matter.\n\nThank you."),
        AppealPlatform("X",
            "https://help.x.com/",
            "X account review request",
            "Hello X Support,\n\nI would like to request a review of my account. Please investigate the issue and provide guidance on the next steps.\n\nThank you."),
        AppealPlatform("YouTube",
            "https://support.google.com/youtube/",
            "YouTube account appeal request",
            "Hello YouTube Support,\n\nI respectfully request a review of my channel or account status. Please guide me through the official appeal process.\n\nThank you."),
        AppealPlatform("LinkedIn",
            "https://www.linkedin.com/help/linkedin/",
            "LinkedIn account review request",
            "Hello LinkedIn Support,\n\nI would appreciate a review of my account restriction. Please let me know how I can resolve this issue through the official process.\n\nThank you."),
        AppealPlatform("Reddit",
            "https://support.reddithelp.com/",
            "Reddit account appeal request",
            "Hello Reddit Support,\n\nPlease review my account issue and guide me through the official appeal process.\n\nThank you."),
        AppealPlatform("Pinterest",
            "https://help.pinterest.com/",
            "Pinterest account review request",
            "Hello Pinterest Support,\n\nI kindly request a review of my account status. Please provide guidance about the next steps.\n\nThank you."),
        AppealPlatform("Microsoft / Outlook",
            "https://support.microsoft.com/account-billing",
            "Microsoft account review request",
            "Hello Microsoft Support,\n\nI need assistance with my account issue. Please guide me through the official recovery or review process.\n\nThank you."),
        AppealPlatform("Apple",
            "https://support.apple.com/",
            "Apple account support request",
            "Hello Apple Support,\n\nI need assistance reviewing an issue with my Apple account. Please guide me through the appropriate official support process.\n\nThank you.")
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = dark
        window.navigationBarColor = dark
        showHome()
    }

    private fun dp(value: Int): Int =
        (value * resources.displayMetrics.density).toInt()

    private fun makeText(
        value: String,
        size: Float,
        color: Int,
        bold: Boolean = false
    ): TextView {
        return TextView(this).apply {
            text = value
            textSize = size
            setTextColor(color)
            if (bold) setTypeface(null, Typeface.BOLD)
            setPadding(dp(4), dp(8), dp(4), dp(8))
        }
    }

    private fun makeButton(label: String, action: () -> Unit): Button {
        return Button(this).apply {
            text = label
            setTextColor(dark)
            textSize = 13f
            isAllCaps = false
            setBackgroundColor(gold)
            setOnClickListener { action() }
        }
    }

    private fun addGap(parent: LinearLayout, height: Int = 10) {
        parent.addView(View(this), LinearLayout.LayoutParams(1, dp(height)))
    }

    private fun addButton(
        parent: LinearLayout,
        label: String,
        action: () -> Unit
    ) {
        parent.addView(
            makeButton(label, action),
            LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                dp(50)
            ).apply {
                bottomMargin = dp(8)
            }
        )
    }

    private fun showHome() {
        root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(18), dp(18), dp(18), dp(18))
            setBackgroundColor(dark)
        }

        val scroll = ScrollView(this)
        scroll.addView(root)

        root.addView(
            makeText("HASSAN X", 17f, gold, true)
        )
        root.addView(
            makeText("APPEAL CENTER", 28f, white, true)
        )
        root.addView(
            makeText(
                "Your account support template assistant",
                14f,
                Color.LTGRAY
            )
        )

        addGap(root, 14)

        searchInput = EditText(this).apply {
            hint = "Search platform..."
            setHintTextColor(Color.GRAY)
            setTextColor(white)
            textSize = 15f
            isSingleLine = true
            inputType = InputType.TYPE_CLASS_TEXT
            setPadding(dp(12), dp(8), dp(12), dp(8))
            setBackgroundColor(cardColor)
        }

        root.addView(
            searchInput,
            LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                dp(52)
            )
        )

        addGap(root, 6)

        addButton(root, "SEARCH APPEALS") {
            val query = searchInput.text.toString().trim()
            val found = platforms.indexOfFirst {
                it.name.contains(query, ignoreCase = true)
            }

            if (query.isBlank()) {
                Toast.makeText(this, "Enter a platform name", Toast.LENGTH_SHORT).show()
            } else if (found >= 0) {
                selectedIndex = found
                showHome()
            } else {
                Toast.makeText(this, "Platform not found", Toast.LENGTH_SHORT).show()
            }
        }

        addGap(root, 10)
        root.addView(makeText("SELECT PLATFORM", 16f, gold, true))

        platforms.forEachIndexed { index, platform ->
            addButton(root, platform.name) {
                selectedIndex = index
                showHome()
            }
        }

        addGap(root, 12)
        root.addView(makeText("APPEAL TEMPLATE", 20f, gold, true))

        platformTitle = makeText(
            platforms[selectedIndex].name,
            18f,
            white,
            true
        )
        root.addView(platformTitle)

        root.addView(
            makeText("Subject: ${platforms[selectedIndex].subject}", 14f, Color.LTGRAY)
        )

        appealText = EditText(this).apply {
            setText(platforms[selectedIndex].message)
            setTextColor(white)
            setHintTextColor(Color.GRAY)
            textSize = 14f
            gravity = Gravity.TOP
            minLines = 8
            setPadding(dp(12), dp(12), dp(12), dp(12))
            setBackgroundColor(cardColor)
        }

        root.addView(
            appealText,
            LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                dp(210)
            )
        )

        addGap(root)

        addButton(root, "COPY APPEAL") {
            val clipboard = getSystemService(CLIPBOARD_SERVICE)
                    as android.content.ClipboardManager
            val clip = android.content.ClipData.newPlainText(
                "Appeal Template",
                appealText.text.toString()
            )
            clipboard.setPrimaryClip(clip)
            Toast.makeText(this, "Appeal copied", Toast.LENGTH_SHORT).show()
            addHistory()
        }

        addButton(root, "OPEN EMAIL DRAFT") {
            val intent = Intent(Intent.ACTION_SENDTO).apply {
                data = Uri.parse("mailto:")
                putExtra(Intent.EXTRA_SUBJECT, platforms[selectedIndex].subject)
                putExtra(Intent.EXTRA_TEXT, appealText.text.toString())
            }
            try {
                startActivity(Intent.createChooser(intent, "Review email with"))
                addHistory()
            } catch (_: Exception) {
                Toast.makeText(this, "No email app found", Toast.LENGTH_SHORT).show()
            }
        }

        addButton(root, "OPEN OFFICIAL SUPPORT PAGE") {
            val intent = Intent(
                Intent.ACTION_VIEW,
                Uri.parse(platforms[selectedIndex].supportUrl)
            )
            startActivity(intent)
            addHistory()
        }

        favoriteButton = makeButton(
            if (platforms[selectedIndex].name in favorites)
                "REMOVE FROM FAVORITES"
            else
                "ADD TO FAVORITES"
        ) {
            val name = platforms[selectedIndex].name
            if (!favorites.add(name)) favorites.remove(name)
            showHome()
        }

        root.addView(
            favoriteButton,
            LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                dp(50)
            ).apply { bottomMargin = dp(8) }
        )

        val navigation = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
        }

        navigation.addView(
            makeButton("PREVIOUS") {
                selectedIndex =
                    (selectedIndex - 1 + platforms.size) % platforms.size
                showHome()
            },
            LinearLayout.LayoutParams(0, dp(50), 1f)
        )

        navigation.addView(
            makeButton("NEXT") {
                selectedIndex = (selectedIndex + 1) % platforms.size
                showHome()
            },
            LinearLayout.LayoutParams(0, dp(50), 1f)
        )

        root.addView(navigation)

        addGap(root, 16)
        root.addView(makeText("FAVORITES", 17f, gold, true))
        root.addView(
            makeText(
                if (favorites.isEmpty()) "No favorites saved yet"
                else favorites.joinToString("\n"),
                14f,
                white
            )
        )

        addGap(root, 12)
        root.addView(makeText("APPEAL HISTORY", 17f, gold, true))

        historyText = makeText(
            if (history.isEmpty()) "No history yet"
            else history.joinToString("\n"),
            14f,
            white
        )
        root.addView(historyText)

        addButton(root, "CLEAR HISTORY") {
            history.clear()
            showHome()
        }

        addGap(root, 15)
        root.addView(
            makeText(
                "Disclaimer: Templates are for guidance only. " +
                    "Follow each platform's official appeal process. " +
                    "Never share passwords or OTPs.",
                12f,
                Color.LTGRAY
            )
        )

        setContentView(scroll)
    }

    private fun addHistory() {
        val name = platforms[selectedIndex].name
        history.remove(name)
        history.add(0, name)
    }
}
