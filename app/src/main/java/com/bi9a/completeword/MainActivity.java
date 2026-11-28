package com.bi9a.completeword;
import android.app.Activity;
import android.os.Bundle;
import android.webkit.WebView;
import android.webkit.WebSettings;
import android.view.Window;
import android.view.WindowManager;

public class MainActivity extends Activity {
  @Override public void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    Window w=getWindow(); w.setStatusBarColor(0xff111827); w.setNavigationBarColor(0xff111827);
    WebView web=new WebView(this); setContentView(web);
    WebSettings s=web.getSettings(); s.setJavaScriptEnabled(true); s.setDomStorageEnabled(true); s.setAllowFileAccess(true); s.setAllowContentAccess(false);
    web.setBackgroundColor(0xff111827); web.loadUrl("file:///android_asset/index.html");
  }
  @Override public void onBackPressed(){ if(((WebView)findViewById(android.R.id.content).getChildAt(0)).canGoBack()) ((WebView)findViewById(android.R.id.content).getChildAt(0)).goBack(); else super.onBackPressed(); }
}
