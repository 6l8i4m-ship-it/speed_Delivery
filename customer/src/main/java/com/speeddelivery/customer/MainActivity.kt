package com.speeddelivery.customer

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import android.widget.Toast

class MainActivity : Activity() {
    private val bg = Color.rgb(10, 16, 15)
    private val panel = Color.rgb(23, 33, 30)
    private val green = Color.rgb(34, 197, 94)
    private var selectedCategory = "مطاعم"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = bg
        window.navigationBarColor = bg

        val scroll = ScrollView(this)
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            layoutDirection = android.view.View.LAYOUT_DIRECTION_RTL
            setPadding(22, 24, 22, 24)
            setBackgroundColor(bg)
        }
        fun label(value: String, size: Float, color: Int = Color.WHITE, bold: Boolean = false) =
            TextView(this).apply {
                text = value
                textSize = size
                setTextColor(color)
                if (bold) setTypeface(null, Typeface.BOLD)
                setPadding(0, 9, 0, 9)
            }

        root.addView(label("SPEED  DELIVERY", 27f, green, true))
        root.addView(label("اطلب اللي تحتاجه… ونوصّله لحد بابك", 18f, Color.WHITE, true))
        root.addView(label("خدمة التوصيل السريع — جسر ديالى والمناطق المجاورة", 13f, Color.LTGRAY))

        val search = android.widget.EditText(this).apply {
            hint = "ابحث عن مطعم أو متجر أو دواء"
            textSize = 15f
            setSingleLine(true)
            setPadding(16, 12, 16, 12)
            setTextColor(Color.WHITE)
            setHintTextColor(Color.GRAY)
            setBackgroundColor(panel)
        }
        root.addView(search, LinearLayout.LayoutParams(-1, -2).apply { topMargin = 18 })

        root.addView(label("شنو تحتاج اليوم؟", 21f, Color.WHITE, true).apply {
            setPadding(0, 22, 0, 8)
        })

        val categories = listOf(
            "مطاعم" to "🍔",
            "ماركت" to "🛒",
            "أدوية" to "💊",
            "طلبات عامة" to "📦"
        )
        categories.forEach { (name, emoji) ->
            val item = Button(this).apply {
                text = "$emoji   $name"
                textSize = 17f
                isAllCaps = false
                setTextColor(Color.WHITE)
                setBackgroundColor(panel)
                gravity = Gravity.CENTER
                setOnClickListener {
                    selectedCategory = name
                    Toast.makeText(this@MainActivity, "اخترت: $name", Toast.LENGTH_SHORT).show()
                }
            }
            root.addView(item, LinearLayout.LayoutParams(-1, 58).apply { topMargin = 9 })
        }

        val order = Button(this).apply {
            text = "ابدأ طلبك"
            textSize = 18f
            isAllCaps = false
            setTextColor(Color.BLACK)
            setBackgroundColor(green)
            setOnClickListener {
                Toast.makeText(
                    this@MainActivity,
                    "قسم $selectedCategory جاهز للربط بنظام الطلبات",
                    Toast.LENGTH_LONG
                ).show()
            }
        }
        root.addView(order, LinearLayout.LayoutParams(-1, 58).apply { topMargin = 22 })

        val info = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(16, 12, 16, 12)
            setBackgroundColor(panel)
        }
        info.addView(label("توصيلك صار أسهل", 18f, green, true))
        info.addView(label("تابع طلبك واعرف مكان المندوب بعد ربط النظام بخادم الشركة.", 14f, Color.LTGRAY))
        root.addView(info, LinearLayout.LayoutParams(-1, -2).apply { topMargin = 22 })
        root.addView(label("الإصدار 1.0 — نسخة أولية", 12f, Color.GRAY))

        scroll.addView(root)
        setContentView(scroll)
    }
}
