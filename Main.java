package br.tempero.caderno;
import android.webkit.*;
import android.content.Intent;
import android.net.Uri;
public class Main extends android.app.Activity {
 WebView web;
 public void onCreate(android.os.Bundle b){
  super.onCreate(b);
  web=new WebView(this);
  setContentView(web);
  web.getSettings().setJavaScriptEnabled(true);
  web.getSettings().setDomStorageEnabled(true);
  web.getSettings().setAllowFileAccess(false);
  web.setWebChromeClient(new WebChromeClient());
  web.setWebViewClient(new WebViewClient(){
   public WebResourceResponse shouldInterceptRequest(WebView v,String u){
    String prefix="https://appassets.androidplatform.net/";
    if(u.startsWith(prefix)){
     String file=u.substring(prefix.length());
     if(file.matches("[a-z0-9.-]+"))try{
      return new WebResourceResponse(file.endsWith(".jpg")?"image/jpeg":"text/html","UTF-8",getAssets().open(file));
     }catch(java.io.IOException ignored){}
     return new WebResourceResponse("text/plain","UTF-8",null);
    }
    return null;
   }
   public boolean shouldOverrideUrlLoading(WebView v,String url){
    if(url.startsWith("https://github.com/brayantenani06-design/tempero/"))
     startActivity(new Intent(Intent.ACTION_VIEW,Uri.parse(url)));
    return true;
   }
  });
  web.addJavascriptInterface(new Share(),"Phone");
  web.loadUrl("https://appassets.androidplatform.net/index.html");
 }
 public class Share {
  @JavascriptInterface public void closeApp(){finish();}
  @JavascriptInterface public void send(String text){
   startActivity(Intent.createChooser(new Intent(Intent.ACTION_SEND).setType("text/plain").putExtra(Intent.EXTRA_TEXT,text),"Compartilhar receita"));
  }
 }
 public void onBackPressed(){web.loadUrl("javascript:backApp()");}
}
