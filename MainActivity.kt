package com.example.paramahansayogananda
import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.drawable.GradientDrawable
import android.view.Gravity
import android.widget.*
class MainActivity:Activity(){val cream=Color.rgb(250,241,228);val saff=Color.rgb(140,79,30);val brown=Color.rgb(74,48,30)
 fun root()=LinearLayout(this).apply{orientation=LinearLayout.VERTICAL;setPadding(26,24,26,20);setBackgroundColor(cream)}
 fun btn(s:String,f:()->Unit)=Button(this).apply{text=s;textSize=17f;setTextColor(Color.WHITE);background=GradientDrawable().apply{cornerRadius=28f;setColor(saff)};setOnClickListener{f()};layoutParams=LinearLayout.LayoutParams(-1,58).apply{setMargins(0,6,0,6)}}
 fun card(s:String)=TextView(this).apply{text=s;textSize=17f;setTextColor(brown);setPadding(20,18,20,18);background=GradientDrawable().apply{cornerRadius=24f;setColor(Color.rgb(255,250,243));setStroke(2,Color.rgb(220,190,150))};layoutParams=LinearLayout.LayoutParams(-1,-2).apply{setMargins(0,8,0,8)}}
 override fun onCreate(b:Bundle?){super.onCreate(b);home()}
 fun home(){val r=root();r.addView(title("ॐ  परमहंस योगानंद"));r.addView(card("आत्मज्ञान • क्रिया योग • भगवद्गीता\n\nएक शांत आध्यात्मिक यात्रा — योगानंदजी और उनकी गुरु-परंपरा की प्रेरणाओं के साथ।"));r.addView(btn("🕉  चार महान गुरु"){page("चार महान गुरु","महावतार बाबाजी\nअनादि क्रिया योग परंपरा के महान योगी के रूप में श्रद्धा से स्मरण।\n\nलाहिड़ी महाशय\nगृहस्थ जीवन में योग-साधना का आदर्श और क्रिया योग के प्रमुख आचार्य।\n\nश्री युक्तेश्वर गिरि\nविवेक, अनुशासन और आत्मज्ञान की गहरी शिक्षाओं के गुरु।\n\nपरमहंस योगानंद\nक्रिया योग और आत्म-साक्षात्कार का संदेश दुनिया तक पहुँचाने वाले महान योगी।")});r.addView(btn("📖  आज का गीता श्लोक"){page("आज का भगवद्गीता श्लोक","अध्याय 2 • श्लोक 47\n\nकर्मण्येवाधिकारस्ते मा फलेषु कदाचन।\nमा कर्मफलहेतुर्भूर्मा ते सङ्गोऽस्त्वकर्मणि॥\n\nसरल अर्थ:\nतुम्हारा अधिकार कर्म करने में है, उसके फल पर नहीं।\n\nआज का आध्यात्मिक संदेश:\nअपने कर्म को पूरी श्रद्धा और ईमानदारी से करो। परिणाम को ईश्वर पर छोड़ दो। जब मन फल की अपेक्षा से मुक्त होता है, तब कर्म बोझ नहीं रहता — वह साधना बन जाता है।")});r.addView(btn("🧘  दैनिक साधना"){page("दैनिक साधना","5 मिनट — शांत बैठकर सहज श्वास।\n\n10 मिनट — ईश्वर का स्मरण और प्रार्थना।\n\n10 मिनट — ध्यान; रीढ़ सीधी और मन भीतर।\n\n5 मिनट — आज के एक अच्छे कर्म का संकल्प।\n\nउन्नत क्रिया योग तकनीकें योग्य गुरु से सीखें।")});r.addView(btn("🌿  क्रिया योग"){page("क्रिया योग","क्रिया योग को योगानंदजी की शिक्षाओं में आत्म-अनुशासन, ध्यान और ईश्वर-साक्षात्कार की दिशा में महत्वपूर्ण साधना के रूप में समझाया गया है।\n\nशुरुआत के लिए नियमित ध्यान, प्रार्थना और एकाग्रता पर ध्यान दें।")});r.addView(btn("📚  योगी की आत्मकथा"){page("योगी की आत्मकथा","‘Autobiography of a Yogi’ परमहंस योगानंदजी के जीवन, गुरु-परंपरा और आध्यात्मिक अनुभवों से परिचित कराती है।\n\nऐप में पुस्तक की सामग्री को अपने शब्दों में संक्षेप और प्रेरणा के रूप में प्रस्तुत किया जाएगा।")});setContentView(r)}
 fun page(h:String,body:String){val r=root();r.addView(title(h));val sv=ScrollView(this);sv.addView(card(body));r.addView(sv,LinearLayout.LayoutParams(-1,0,1f));r.addView(btn("← वापस"){home()});setContentView(r)}
 fun title(s:String,x:Float=28f)=TextView(this).apply{text=s;textSize=x;setTextColor(saff);gravity=Gravity.CENTER;setPadding(8,10,8,14)}
 fun padding(a:Int,b:Int,c:Int,d:Int) { setPadding(a,b,c,d) }
}
