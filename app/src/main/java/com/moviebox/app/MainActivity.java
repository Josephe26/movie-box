package com.moviebox.app;
import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.webkit.*;
import android.widget.Toast;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
public class MainActivity extends Activity {
    WebView web;
    public class Bridge {
        @JavascriptInterface public void copyNumber(String n){
            ClipboardManager c=(ClipboardManager)getSystemService(Context.CLIPBOARD_SERVICE);
            c.setPrimaryClip(ClipData.newPlainText("MTN",n));
            runOnUiThread(()->Toast.makeText(MainActivity.this,"MTN number copied",Toast.LENGTH_SHORT).show());
        }
        @JavascriptInterface public void openUrl(String url){
            startActivity(new Intent(Intent.ACTION_VIEW,Uri.parse(url)));
        }
    }
    protected void onCreate(Bundle b){
        super.onCreate(b);
        web=new WebView(this);
        web.getSettings().setJavaScriptEnabled(true);
        web.getSettings().setDomStorageEnabled(true);
        web.addJavascriptInterface(new Bridge(),"Android"); web.addJavascriptInterface(new B2(),"Player");
        web.setWebViewClient(new WebViewClient());
        setContentView(web);
        web.loadUrl("file:///android_asset/index.html");
    }
    class B2{ @android.webkit.JavascriptInterface public void playVideo(String u){ Intent i=new Intent(MainActivity.this,PlayerActivity.class); i.putExtra("url",u); startActivity(i);} }
 public void onBackPressed(){ if(web.canGoBack()) web.goBack(); else super.onBackPressed(); }
}
