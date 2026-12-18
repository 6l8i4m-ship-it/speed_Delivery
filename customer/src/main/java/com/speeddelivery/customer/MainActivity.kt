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
    private val bg = Color.rgb(8, 15, 13)
    private val panel = Color.rgb(20, 32, 28)
    private val green = Color.rgb(34, 197, 94)
    private var selectedCategory = "مطاعم"
    private lateinit var categoryViews: List<TextView>
    private lateinit var nameInput: EditText
    private lateinit var phoneInput: EditText
    private lateinit var addressInput: EditText
    private lateinit var detailsInput: EditText
    private lateinit var confirmation: TextView

    private fun shape(color: Int, radius: Float = 16f, stroke: Int = Color.TRANSPARENT) =
        GradientDrawable().apply {
            setColor(color)
            cornerRadius = radius
            if (stroke != Color.TRANSPARENT) setStroke(2, stroke)
        }

    private fun label(value: String, size: Float, color: Int = Color.WHITE, bold: Boolean = false) =
        TextView(this).apply {
            text = value
            textSize = size
            setTextColor(color)
            gravity = Gravity.RIGHT or Gravity.CENTER_VERTICAL
            if (bold) setTypeface(null, Typeface.BOLD)
            setPadding(0, 8, 0, 8)
        }

    private fun field(hintText: String, multiline: Boolean = false): EditText =
        EditText(this).apply {
            hint = hintText
            textSize = 15f
            setTextColor(Color.WHITE)
            setHintTextColor(Color.rgb(160, 174, 166))
            gravity = Gravity.RIGHT or Gravity.CENTER_VERTICAL
            layoutDirection = View.LAYOUT_DIRECTION_RTL
            setPadding(16, 12, 16, 12)
            background = shape(panel, 12f)
            if (multiline) {
                minLines = 3
                gravity = Gravity.RIGHT or Gravity.TOP
            } else {
                setSingleLine(true)
            }
        }

    private fun section(root: LinearLayout, title: String) {
        root.addView(label(title, 19f, Color.WHITE, true).apply {
            setPadding(0, 20, 0, 8)
        })
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = bg
        window.navigationBarColor = bg

        val scroll = ScrollView(this)
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            layoutDirection = View.LAYOUT_DIRECTION_RTL
            setPadding(20, 18, 20, 24)
            setBackgroundColor(bg)
        }

        root.addView(label("SPEED DELIVERY", 27f, green, true))
        root.addView(label("طلبك يوصل لحد بابك", 23f, Color.WHITE, true))
        root.addView(label("خدمة جسر ديالى والمناطق المجاورة", 14f, Color.LTGRAY))
        
        val banner = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(16, 14, 16, 14)
            background = shape(panel, 16f)
        }
        banner.addView(label("توصيل سريع وبكل سهولة", 18f, green, true))
        banner.addView(label("اختار نوع طلبك، اكتب عنوانك ورقمك، وإدارة SPEED تتولى متابعة طلبك.", 14f, Color.LTGRAY))
        root.addView(banner, LinearLayout.LayoutParams(-1, -2).apply { topMargin = 18 })

        section(root, "شنو تحتاج اليوم؟")
        val categories = listOf("مطاعم", "ماركت", "أدوية", "طلبات عامة")
        categoryViews = categories.map { category ->
            TextView(this).apply {
                text = when (category) {
                    "مطاعم" -> "🍔   مطاعم"
                    "ماركت" -> "🛒   ماركت"
                    "أدوية" -> "💊   أدوية"
                    else -> "📦   طلبات عامة"
                }
                textSize = 17f
                setTextColor(Color.WHITE)
                typeface = Typeface.DEFAULT_BOLD
                gravity = Gravity.CENTER
                background = shape(if (category == selectedCategory) green else panel, 13f)
                isClickable = true
                isFocusable = true
                setOnClickListener {
                    selectedCategory = category
                    refreshCategories()
                }
            }.also { view ->
                root.addView(view, LinearLayout.LayoutParams(-1, 54).apply { topMargin = 8 })
            }
        }

        section(root, "معلومات التوصيل")
        nameInput = field("الاسم الكامل")
        phoneInput = field("رقم الهاتف", false).apply { inputType = 3 }
        addressInput = field("العنوان بالتفصيل — المنطقة، أقرب نقطة دالة", true)
        detailsInput = field("اكتب تفاصيل طلبك هنا", true)
        listOf(nameInput, phoneInput, addressInput, detailsInput).forEachIndexed { index, view ->
            root.addView(view, LinearLayout.LayoutParams(-1, if (index >= 2) 104 else 54).apply {
                topMargin = 9
            })
        }

        val payment = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(16, 12, 16, 12)
            background = shape(panel, 13f)
        }
        payment.addView(label("طريقة الدفع", 17f, Color.WHITE, true))
        payment.addView(label("الدفع نقداً عند استلام الطلب", 15f, green, true))
        root.addView(payment, LinearLayout.LayoutParams(-1, -2).apply { topMargin = 18 })

        val submit = TextView(this).apply {
            text = "إرسال طلب التوصيل"
            textSize = 18f
            setTextColor(Color.BLACK)
            typeface = Typeface.DEFAULT_BOLD
            gravity = Gravity.CENTER
            background = shape(green, 13f)
            isClickable = true
            isFocusable = true
            setOnClickListener { submitOrder() }
        }
        root.addView(submit, LinearLayout.LayoutParams(-1, 58).apply { topMargin = 18 })

        confirmation = label("", 14f, green, true)
        root.addView(confirmation)
        root.addView(label("تنبيه: هذه نسخة تجريبية. إرسال الطلب إلى الشركة والتتبع المباشر يتطلبان تفعيل خادم النظام.", 12f, Color.GRAY))

        scroll.addView(root)
        setContentView(scroll)
    }

    private fun refreshCategories() {
        categoryViews.forEachIndexed { index, view ->
            view.background = shape(
                if (listOf("مطاعم", "ماركت", "أدوية", "طلبات عامة")[index] == selectedCategory) green else panel,
                13f
            )
        }
    }

    private fun submitOrder() {
        val name = nameInput.text.toString().trim()
        val phone = phoneInput.text.toString().trim()
        val address = addressInput.text.toString().trim()
        val details = detailsInput.text.toString().trim()
        if (name.isEmpty() || phone.length < 7 || address.isEmpty() || details.isEmpty()) {
            Toast.makeText(this, "يرجى إكمال الاسم والهاتف والعنوان وتفاصيل الطلب", Toast.LENGTH_LONG).show()
            return
        }
        val prefs = getSharedPreferences("speed_customer_draft", MODE_PRIVATE)
        val orderNumber = "SD-" + System.currentTimeMillis().toString().takeLast(8)
        prefs.edit()
            .putString("last_order_number", orderNumber)
            .putString("last_order_name", name)
            .putString("last_order_phone", phone)
            .putString("last_order_address", address)
            .putString("last_order_category", selectedCategory)
            .putString("last_order_details", details)
            .putString("last_order_payment", "cash")
            .apply()
        confirmation.text = "تم حفظ مسودة طلبك محلياً برقم $orderNumber. لم تُرسل للشركة بعد."
        Toast.makeText(this, "حُفظت مسودة الطلب على هذا الجهاز", Toast.LENGTH_LONG).show()
    }
}
