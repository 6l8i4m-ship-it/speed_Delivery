package com.speeddelivery.driver

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {
    private val bg = Color.rgb(3, 8, 20)
    private val panel = Color.rgb(12, 24, 46)
    private val blue = Color.rgb(0, 132, 255)
    private val cyan = Color.rgb(0, 205, 255)
    private lateinit var status: TextView
    private var working = false

    private fun card() = GradientDrawable().apply {
        setColor(panel); cornerRadius = 22f; setStroke(2, Color.rgb(28,75,130))
    }
    private fun text(value:String,size:Float,color:Int=Color.WHITE,bold:Boolean=false)=
        TextView(this).apply {
            text=value; textSize=size; setTextColor(color); gravity=Gravity.RIGHT or Gravity.CENTER_VERTICAL
            if(bold) setTypeface(null,Typeface.BOLD); setPadding(0,10,0,10)
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor=bg; window.navigationBarColor=bg
        val root=LinearLayout(this).apply {
            orientation=LinearLayout.VERTICAL; layoutDirection=android.view.View.LAYOUT_DIRECTION_RTL
            setPadding(22,28,22,20); setBackgroundColor(bg)
        }
        root.addView(text("SPEED",32f,cyan,true))
        root.addView(text("أهلاً بك في تطبيق السائق",20f,Color.WHITE,true))
        status=text("● حسابك بانتظار تفعيل الإدارة",15f,cyan)
        root.addView(status)
        val card=LinearLayout(this).apply {
            orientation=LinearLayout.VERTICAL; setPadding(18,18,18,18); background=card()
        }
        card.addView(text("الطلبات الجديدة",21f,Color.WHITE,true))
        card.addView(text("ستظهر هنا الطلبات التي توزعها إدارة الشركة عليك.",15f,Color.LTGRAY))
        root.addView(card,LinearLayout.LayoutParams(-1,-2).apply { topMargin=24 })
        root.addView(text("حالة العمل",20f,Color.WHITE,true).apply { setPadding(0,24,0,8) })
        val toggle=Button(this).apply {
            text="بدء العمل"
            setOnClickListener {
                working=!working
                text=if(working) "إيقاف العمل" else "بدء العمل"
                status.text=if(working) "● متاح لاستقبال الطلبات — بانتظار تفعيل الإدارة" else "● متوقف عن استقبال الطلبات"
            }
        }
        root.addView(toggle,LinearLayout.LayoutParams(-1,-2))
        val gps=LinearLayout(this).apply { orientation=LinearLayout.VERTICAL; setPadding(18,16,18,16); background=card() }
        gps.addView(text("الموقع GPS",19f,Color.WHITE,true))
        gps.addView(text("سيتم تفعيل مشاركة الموقع المباشر بعد ربط خدمة الخرائط وخادم الشركة.",14f,Color.LTGRAY))
        root.addView(gps,LinearLayout.LayoutParams(-1,-2).apply { topMargin=18 })
        root.addView(text("SPEED • جسر ديالى والمناطق المجاورة",12f,Color.GRAY))
        setContentView(root)
    }
}