package com.speeddelivery.driver

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {
    private val bg = Color.rgb(10, 16, 15)
    private val panel = Color.rgb(23, 33, 30)
    private val green = Color.rgb(34, 197, 94)
    private lateinit var status: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = bg
        window.navigationBarColor = bg
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(22, 28, 22, 20)
            setBackgroundColor(bg)
        }
        fun text(value: String, size: Float, color: Int = Color.WHITE, bold: Boolean = false): TextView =
            TextView(this).apply {
                text = value; textSize = size; setTextColor(color)
                if (bold) setTypeface(null, android.graphics.Typeface.BOLD)
                setPadding(0, 10, 0, 10)
            }
        root.addView(text("SPEED  DELIVERY", 26f, green, true))
        root.addView(text("لوحة السائق", 18f))
        status = text("● متصل بالتطبيق — بانتظار تفعيل حساب السائق", 14f, green)
        root.addView(status)
        val card = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(18, 14, 18, 14)
            setBackgroundColor(panel)
        }
        card.addView(text("الطلبات الجديدة", 21f, Color.WHITE, true))
        card.addView(text("لا توجد طلبات مسندة إليك حالياً.\nستظهر هنا الطلبات التي توزعها إدارة الشركة.", 16f, Color.LTGRAY))
        root.addView(card, LinearLayout.LayoutParams(-1, -2).apply { topMargin = 22 })
        root.addView(text("حالة العمل", 20f, Color.WHITE, true))
        val toggle = Button(this).apply {
            text = "بدء العمل"
            setOnClickListener {
                val active = text == "بدء العمل"
                this.text = if (active) "إيقاف العمل" else "بدء العمل"
                status.text = if (active) "● أنت متاح — بانتظار طلب من الإدارة" else "● متوقف عن استقبال الطلبات"
            }
        }
        root.addView(toggle, LinearLayout.LayoutParams(-1, -2).apply { topMargin = 16 })
        root.addView(text("الموقع GPS", 20f, Color.WHITE, true))
        root.addView(text("يحتاج التطبيق إلى ربط خدمة الخرائط وخادم الشركة لعرض موقعك وإرسال الطلبات مباشرة.", 14f, Color.LTGRAY))
        root.addView(text("الإصدار 1.0 — نسخة أولية", 12f, Color.GRAY))
        setContentView(root)
    }
}
