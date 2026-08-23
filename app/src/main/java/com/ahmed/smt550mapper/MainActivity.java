package com.ahmed.smt550mapper;
import android.app.*;import android.os.*;import android.provider.Settings;import android.content.*;import android.graphics.Color;import android.view.*;import android.widget.*;
public class MainActivity extends Activity{
 SharedPreferences p; EditText[] e=new EditText[8]; String[] n={"Attack X","Attack Y","Jump X","Jump Y","Kick X","Kick Y","Weapon X","Weapon Y"}; int[] d={1030,650,1140,650,930,650,1180,650};
 public void onCreate(Bundle b){super.onCreate(b);p=getSharedPreferences("mapper",0); LinearLayout l=new LinearLayout(this);l.setOrientation(LinearLayout.VERTICAL);l.setPadding(20,15,20,15);
 TextView t=new TextView(this);t.setText("SM-T550 Gamepad Mapper\nUSB Gamepad → Touch");t.setTextSize(23);t.setTextColor(Color.BLACK);l.addView(t);
 Button a=new Button(this);a.setText("فتح Accessibility");a.setOnClickListener(v->startActivity(new Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS)));l.addView(a);
 for(int i=0;i<8;i++){e[i]=new EditText(this);e[i].setInputType(2);e[i].setHint(n[i]);e[i].setText(""+p.getInt("v"+i,d[i]));l.addView(e[i]);}
 Button s=new Button(this);s.setText("حفظ");s.setOnClickListener(v->{SharedPreferences.Editor x=p.edit();for(int i=0;i<8;i++){try{x.putInt("v"+i,Integer.parseInt(e[i].getText().toString()));}catch(Exception z){}}x.apply();Toast.makeText(this,"تم الحفظ",0).show();});l.addView(s);TextView m=new TextView(this);m.setText("\nA=Attack   B=Kick   X=Jump   Y=Weapon\nD-Pad=Movement   START=On/Off");m.setTextSize(16);l.addView(m);setContentView(new ScrollView(this){{addView(l);}});}
}
