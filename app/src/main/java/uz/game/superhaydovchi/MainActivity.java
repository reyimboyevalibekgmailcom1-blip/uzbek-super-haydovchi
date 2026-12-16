package uz.game.superhaydovchi;
import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebSettings;
import android.webkit.WebView;
public class MainActivity extends Activity {
 @Override public void onCreate(Bundle b) {
  super.onCreate(b);
  getWindow().getDecorView().setSystemUiVisibility(5894|1024|512);
  WebView w=new WebView(this);
  WebSettings s=w.getSettings(); s.setJavaScriptEnabled(true); s.setDomStorageEnabled(false);
  w.setBackgroundColor(0xff87ceeb); w.loadUrl("file:///android_asset/index.html"); setContentView(w);
 }
}
