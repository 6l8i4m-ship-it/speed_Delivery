package com.speeddelivery.customer

import android.app.Activity
import android.app.AlertDialog
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.view.Gravity
import android.view.View
import android.widget.*

class MainActivity : Activity() {
    private val bg = Color.rgb(4, 9, 22)
    private val panel = Color.rgb(13, 25, 46)
    private val panel2 = Color.rgb(18, 38, 68)
    private val blue = Color.rgb(0, 126, 255)
    private val cyan = Color.rgb(0, 205, 255)
    private var selectedCategory = "الكل"
    private lateinit var page: LinearLayout
    private lateinit var nameInput: EditText
    private lateinit var phoneInput: EditText
    private lateinit var addressInput: EditText
    private lateinit var detailsInput: EditText

    private fun bg(color:Int, radius:Float=18f, stroke:Int=Color.TRANSPARENT) =
        GradientDrawable().apply { setColor(color); cornerRadius=radius; if(stroke!=Color.TRANSPARENT) setStroke(2,stroke) }
    private fun txt(s:String, size:Float, color:Int=Color.WHITE, bold:Boolean=false) =
        TextView(this).apply { text=s; textSize=size; setTextColor(color); gravity=Gravity.RIGHT or Gravity.CENTER_VERTICAL; if(bold)setTypeface(null,Typeface.BOLD); setPadding(0,6,0,6) }
    private fun button(s:String, action:()->Unit) = TextView(this).apply {
        text=s; textSize=15f; setTextColor(Color.WHITE); gravity=Gravity.CENTER; typeface=Typeface.DEFAULT_BOLD
        background=bg(blue,14f); setPadding(16,12,16,12); isClickable=true; setOnClickListener{action()}
    }
    private fun field(h:String, multi:Boolean=false)=EditText(this).apply {
        hint=h; textSize=15f; setTextColor(Color.WHITE); setHintTextColor(Color.rgb(145,165,195))
        gravity=Gravity.RIGHT or if(multi) Gravity.TOP else Gravity.CENTER_VERTICAL
        layoutDirection=View.LAYOUT_DIRECTION_RTL; setPadding(15,12,15,12); background=bg(panel,13f,Color.rgb(35,80,135))
        if(multi) minLines=3 else setSingleLine(true)
    }
    private fun addSpace(root:LinearLayout,h:Int=12){ root.addView(View(this),LinearLayout.LayoutParams(1,h)) }
    private fun heading(root:LinearLayout,s:String){ root.addView(txt(s,20f,Color.WHITE,true)); addSpace(root,7) }

    override fun onCreate(savedInstanceState:Bundle?){ super.onCreate(savedInstanceState)
        window.statusBarColor=bg; window.navigationBarColor=bg
        showHome()
    }
    private fun base():LinearLayout = LinearLayout(this).apply {
        orientation=LinearLayout.VERTICAL; layoutDirection=View.LAYOUT_DIRECTION_RTL
        setPadding(18,14,18,18); setBackgroundColor(bg)
    }
    private fun showHome(){
        val scroll=ScrollView(this)
        page=base()
        val top=LinearLayout(this).apply{orientation=LinearLayout.HORIZONTAL;gravity=Gravity.CENTER_VERTICAL}
        val brand=LinearLayout(this).apply{orientation=LinearLayout.VERTICAL;weightSum=1f}
        brand.addView(txt("SPEED",30f,cyan,true)); brand.addView(txt("جسر ديالى والمناطق المجاورة",13f,Color.LTGRAY))
        top.addView(brand,LinearLayout.LayoutParams(0,-2,1f))
        top.addView(txt("🔔",25f,Color.WHITE).apply{gravity=Gravity.CENTER},LinearLayout.LayoutParams(46,50))
        top.addView(txt("📍 جسر ديالى  ⌄",14f,Color.WHITE,true).apply{gravity=Gravity.CENTER;background=bg(panel,14f);setPadding(10,8,10,8)})
        page.addView(top); addSpace(page,14)
        val search=EditText(this).apply{
            hint="ابحث عن مطعم أو منتج...";textSize=15f;setTextColor(Color.WHITE);setHintTextColor(Color.LTGRAY)
            layoutDirection=View.LAYOUT_DIRECTION_RTL;gravity=Gravity.RIGHT or Gravity.CENTER_VERTICAL
            setPadding(16,8,16,8);background=bg(panel,16f,Color.rgb(35,80,135));setCompoundDrawablesWithIntrinsicBounds(android.R.drawable.ic_menu_search,0,0,0)
        }
        page.addView(search,LinearLayout.LayoutParams(-1,52));addSpace(page,15)
        val hero=LinearLayout(this).apply{
            orientation=LinearLayout.VERTICAL;layoutDirection=View.LAYOUT_DIRECTION_RTL;setPadding(18,17,18,17)
            background=GradientDrawable(GradientDrawable.Orientation.RIGHT_LEFT,intArrayOf(Color.rgb(0,105,235),Color.rgb(5,30,75))).apply{cornerRadius=22f;setStroke(2,Color.rgb(0,170,255))}
        }
        hero.addView(txt("كل احتياجاتك.. بلمسة واحدة",21f,Color.WHITE,true))
        hero.addView(txt("اطلب من مطاعمك ومتاجرك المفضلة",14f,Color.rgb(220,240,255)))
        addSpace(hero,12);hero.addView(button("اطلب الآن  ←"){showOrder("طلبات عامة")},LinearLayout.LayoutParams(-1,48))
        page.addView(hero);addSpace(page,19)
        heading(page,"تسوّق حسب القسم")
        val cats=LinearLayout(this).apply{orientation=LinearLayout.HORIZONTAL;layoutDirection=View.LAYOUT_DIRECTION_RTL}
        val horizontal=HorizontalScrollView(this).apply{isHorizontalScrollBarEnabled=false;addView(cats)}
        listOf("🍔\nمطاعم","🛒\nماركت","💊\nأدوية","📦\nطلبات عامة").forEachIndexed{i,c->
            val v=TextView(this).apply{text=c;textSize=15f;setTextColor(Color.WHITE);gravity=Gravity.CENTER;background=bg(panel2,16f,Color.rgb(30,85,145));setPadding(20,12,20,12);isClickable=true;setOnClickListener{showOrder(listOf("مطاعم","ماركت","أدوية","طلبات عامة")[i])}}
            cats.addView(v,LinearLayout.LayoutParams(112,90).apply{leftMargin=7;rightMargin=7})
        }
        page.addView(horizontal);addSpace(page,19)
        val row=LinearLayout(this).apply{orientation=LinearLayout.HORIZONTAL;gravity=Gravity.CENTER_VERTICAL}
        row.addView(txt("الأكثر طلباً",20f,Color.WHITE,true),LinearLayout.LayoutParams(0,-2,1f))
        row.addView(txt("عرض الكل  ‹",14f,cyan,true))
        page.addView(row);addSpace(page,8)
        shopCard("🍔","مطعم البرجر الملكي","برجر • وجبات سريعة","⭐ 4.8   •   توصيل حسب المسافة")
        shopCard("🍕","بيتزا هت","بيتزا • معجنات","⭐ 4.7   •   توصيل حسب المسافة")
        shopCard("🛒","ماركت المنطقة","مواد غذائية واحتياجات يومية","⭐ 4.6   •   توصيل حسب المسافة")
        shopCard("💊","صيدلية قريبة","أدوية ومستلزمات صحية","⭐ 4.9   •   توصيل حسب المسافة")
        addSpace(page,15)
        val nav=LinearLayout(this).apply{orientation=LinearLayout.HORIZONTAL;background=bg(panel,18f);gravity=Gravity.CENTER}
        listOf("⌂\nالرئيسية","▣\nطلباتي","♡\nالمفضلة","☻\nحسابي").forEachIndexed{i,s->
            nav.addView(txt(s,13f,if(i==0)cyan else Color.LTGRAY,true).apply{gravity=Gravity.CENTER;setOnClickListener{if(i==1)showOrders() else if(i==2)Toast.makeText(this@MainActivity,"المفضلة ستتوفر بعد ربط النظام",Toast.LENGTH_SHORT).show() else if(i==3)showAccount()}},LinearLayout.LayoutParams(0,62,1f))
        }
        page.addView(nav);scroll.addView(page);setContentView(scroll)
    }
    private fun shopCard(emoji:String,title:String,sub:String,rating:String){
        val card=LinearLayout(this).apply{orientation=LinearLayout.HORIZONTAL;layoutDirection=View.LAYOUT_DIRECTION_RTL;gravity=Gravity.CENTER_VERTICAL;setPadding(12,10,12,10);background=bg(panel,17f,Color.rgb(28,65,110));isClickable=true;setOnClickListener{showOrder(title)}}
        card.addView(TextView(this).apply{text=emoji;textSize=34f;gravity=Gravity.CENTER;background=bg(panel2,14f);setPadding(12,12,12,12)},LinearLayout.LayoutParams(76,76))
        val info=LinearLayout(this).apply{orientation=LinearLayout.VERTICAL;setPadding(12,0,0,0)}
        info.addView(txt(title,17f,Color.WHITE,true));info.addView(txt(sub,13f,Color.LTGRAY));info.addView(txt(rating,12f,cyan,true))
        card.addView(info,LinearLayout.LayoutParams(0,-2,1f));page.addView(card);addSpace(page,9)
    }
    private fun showOrder(category:String){
        selectedCategory=category
        val scroll=ScrollView(this);page=base()
        page.addView(txt("طلب جديد",25f,Color.WHITE,true));page.addView(txt("الفئة: $category",15f,cyan,true));addSpace(page,12)
        heading(page,"معلومات التوصيل")
        nameInput=field("الاسم الكامل");phoneInput=field("رقم الهاتف").apply{inputType=3}
        addressInput=field("العنوان بالتفصيل — المنطقة وأقرب نقطة دالة",true);detailsInput=field("اكتب تفاصيل طلبك هنا",true)
        listOf(nameInput,phoneInput,addressInput,detailsInput).forEach{page.addView(it,LinearLayout.LayoutParams(-1,if(it===addressInput||it===detailsInput)100 else 54));addSpace(page,9)}
        val pay=LinearLayout(this).apply{orientation=LinearLayout.VERTICAL;setPadding(15,12,15,12);background=bg(panel,15f)}
        pay.addView(txt("طريقة الدفع",17f,Color.WHITE,true));pay.addView(txt("الدفع نقداً عند استلام الطلب",15f,cyan,true));page.addView(pay);addSpace(page,15)
        page.addView(button("إرسال الطلب"){submitOrder() },LinearLayout.LayoutParams(-1,54));addSpace(page,10)
        page.addView(button("رجوع للرئيسية"){showHome()},LinearLayout.LayoutParams(-1,48))
        scroll.addView(page);setContentView(scroll)
    }
    private fun submitOrder(){
        val n=nameInput.text.toString().trim();val p=phoneInput.text.toString().trim();val a=addressInput.text.toString().trim();val d=detailsInput.text.toString().trim()
        if(n.isEmpty()||p.length<7||a.isEmpty()||d.isEmpty()){Toast.makeText(this,"أكمل معلومات التوصيل كلها",Toast.LENGTH_LONG).show();return}
        val id="SD-"+System.currentTimeMillis().toString().takeLast(8)
        getSharedPreferences("speed_customer_draft",MODE_PRIVATE).edit().putString("last_order_number",id).putString("last_order_name",n).putString("last_order_phone",p).putString("last_order_address",a).putString("last_order_category",selectedCategory).putString("last_order_details",d).putString("last_order_payment","cash").apply()
        AlertDialog.Builder(this).setTitle("تم حفظ الطلب").setMessage("رقم المسودة: $id\nحُفظ الطلب على الجهاز فقط، ولم يُرسل للشركة بعد.").setPositiveButton("حسناً",null).show()
    }
    private fun showOrders(){AlertDialog.Builder(this).setTitle("طلباتي").setMessage("سيظهر سجل الطلبات بعد ربط التطبيق بخادم الشركة.").setPositiveButton("حسناً",null).show()}
    private fun showAccount(){AlertDialog.Builder(this).setTitle("حسابي").setMessage("ملف الحساب وتسجيل الدخول سيكتملان ضمن ربط النظام.").setPositiveButton("حسناً",null).show()}
}