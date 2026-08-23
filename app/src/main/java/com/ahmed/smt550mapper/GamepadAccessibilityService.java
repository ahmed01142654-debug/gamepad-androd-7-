package com.ahmed.smt550mapper;
import android.content.SharedPreferences;
import android.accessibilityservice.*;import android.graphics.Path;import android.view.*;import android.view.accessibility.AccessibilityEvent;
public class GamepadAccessibilityService extends AccessibilityService{
 boolean on=true; public void onAccessibilityEvent(AccessibilityEvent e){} public void onInterrupt(){}
 protected boolean onKeyEvent(KeyEvent e){if(e.getAction()!=KeyEvent.ACTION_DOWN)return false;int k=e.getKeyCode();if(k==KeyEvent.KEYCODE_BUTTON_START){on=!on;return true;}if(!on)return false;switch(k){case KeyEvent.KEYCODE_BUTTON_A:tap(0,1);return true;case KeyEvent.KEYCODE_BUTTON_B:tap(4,5);return true;case KeyEvent.KEYCODE_BUTTON_X:tap(2,3);return true;case KeyEvent.KEYCODE_BUTTON_Y:tap(6,7);return true;case KeyEvent.KEYCODE_DPAD_LEFT:tapXY(220,650);return true;case KeyEvent.KEYCODE_DPAD_RIGHT:tapXY(360,650);return true;case KeyEvent.KEYCODE_DPAD_UP:tapXY(290,590);return true;case KeyEvent.KEYCODE_DPAD_DOWN:tapXY(290,710);return true;}return false;}
 void tap(int x,int y){SharedPreferences p=getSharedPreferences("mapper",0);tapXY(p.getInt("v"+x,0),p.getInt("v"+y,0));}
 void tapXY(float x,float y){Path q=new Path();q.moveTo(x,y);GestureDescription g=new GestureDescription.Builder().addStroke(new GestureDescription.StrokeDescription(q,0,60)).build();dispatchGesture(g,null,null);}
}
