package com.speeddelivery.customer

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.view.Gravity
import android.view.View
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import android.widget.Toast

class MainActivity : Activity() {
    private val bg = Color.rgb(10, 16, 15)
    private val panel = Color.rgb(23, 33, 30)
    private val green = Color.rgb(34, 197, 94)
    private var selectedCategory = "مطاعم"

    private fun shape(color: Int, radius: Float = 14f) = GradientDrawable().apply {
        setColor(color)
        cornerRadius = radius
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = bg
        window.navigationBarColor = bg

        val scroll = ScrollView(this)
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            layoutDirection = View.LAYOUT_DIRECTION_RTL
            setPadding(22, 24, 22, 24)
            setBackgroundColor(bg)
        }

        fun label(value: String, size: Float, color: Int = Color.WHITE, bold: Boolean = false) =
            TextView(this).apply {
                text = value
                textSize = size
                setTextColor(color)
                gravity = Gravity.RIGHT or Gravity.CENTER_VERTICAL
                if (bold) setTypeface(null, Typeface.BOLD)
                setPadding(0, 9, 0, 9)
            }

        root.addView(label("SPEED  DELIVERY", 27f, green, true))
        root.addView(label("اطلب اللي تحتاجه… ونوصّله لحد بابك", 20f, Color.WHITE, true))
        root.addView(label("خدمة التوصيل السريع — جسر ديالى والمناطق المجاورة", 14f, Color.LTGRAY))

        val search = EditText(this).apply {
            hint = "ابحث عن مطعم أو متجر أو دواء"
            textSize = 15f
            setSingleLine(true)
            gravity = Gravity.RIGHT or Gravity.CENTER_VERTICAL
            layoutDirection = View.LAYOUT_DIRECTION_RTL
            setPadding(16, 12, 16, 12)
            setTextColor(Color.WHITE)
            setHintTextColor(Color.LTGRAY)
            background = shape(panel, 12f)
        }
        root.addView(search, LinearLayout.LayoutParams(-1, 54).apply { topMargin = 18 })

        root.addView(label("شنو تحتاج اليوم؟", 22f, Color.WHITE, true).apply {
            setPadding(0, 22, 0, 10)
        })

        val categories = listOf(
            "مطاعم" to "🍔",
            "ماركت" to "🛒",
            "أدوية" to "💊",
            "طلبات عامة" to "📦"
        )
        categories.forEach { (name, emoji) ->
            val item = TextView(this).apply {
                text = "$emoji     $name"
                textSize = 18f
                setTextColor(Color.WHITE)
                typeface = Typeface.DEFAULT_BOLD
                gravity = Gravity.CENTER
                background = shape(panel, 12f)
                isClickable = true
                isFocusable = true
                setOnClickListener {
                    selectedCategory = name
                    Toast.makeText(this@MainActivity, "اخترت: $name", Toast.LENGTH_SHORT).show()
                }
            }
            root.addView(item, LinearLayout.LayoutParams(-1, 58).apply { topMargin = 9 })
        }

        val order = TextView(this).apply {
            text = "ابدأ طلبك"
            textSize = 19f
            setTextColor(Color.BLACK)
            typeface = Typeface.DEFAULT_BOLD
            gravity = Gravity.CENTER
            background = shape(green, 12f)
            isClickable = true
            isFocusable = true
            setOnClickListener {
                Toast.makeText(
                    this@MainActivity,
                    "اخترت قسم $selectedCategory — ربط الطلبات قيد التطوير",
                    Toast.LENGTH_LONG
                ).show()
            }
        }
        root.addView(order, LinearLayout.LayoutParams(-1, 58).apply { topMargin = 20 })

        val info = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            layoutDirection = View.LAYOUT_DIRECTION_RTL
            setPadding(16, 12, 16, 12)
            background = shape(panel, 12f)
        }
        info.addView(label("توصيلك صار أسهل", 19f, green, true))
        info.addView(label("تابع طلبك واعرف مكان المندوب بعد ربط النظام بخادم الشركة.", 15f, Color.LTGRAY))
        root.addView(info, LinearLayout.LayoutParams(-1, -2).apply { topMargin = 22 })
        root.addView(label("الإصدار 1.1 — نسخة تجريبية", 12f, Color.GRAY))

        scroll.addView(root)
        setContentView(scroll)
    }
}
