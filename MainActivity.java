package com.smashmania.game;
import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebView;
import android.webkit.WebViewClient;
public class MainActivity extends Activity {
 private WebView game;
 @Override public void onCreate(Bundle state) {
  super.onCreate(state);
  getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_FULLSCREEN | View.SYSTEM_UI_FLAG_HIDE_NAVIGATION | View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY);
  game = new WebView(this);
  game.getSettings().setJavaScriptEnabled(true);
  game.getSettings().setDomStorageEnabled(true);
  game.getSettings().setAllowFileAccess(false);
  game.getSettings().setAllowContentAccess(false);
  game.getSettings().setBlockNetworkLoads(true);
  game.setWebViewClient(new WebViewClient() {
   @Override public boolean shouldOverrideUrlLoading(WebView view, String url) { return true; }
  });
  setContentView(game);
  game.loadDataWithBaseURL("https://smashmania.local/", readGame(), "text/html", "UTF-8", null);
 }
 private String readGame() {
  try (java.io.InputStream in = getAssets().open("index.html"); java.util.Scanner scanner = new java.util.Scanner(in,"UTF-8").useDelimiter("\\A")) { return scanner.hasNext()?scanner.next():""; }
  catch (java.io.IOException e) { return "<p>Erro ao carregar o jogo.</p>"; }
 }
 @Override protected void onPause(){ if(game!=null){game.onPause();game.pauseTimers();} super.onPause(); }
 @Override protected void onResume(){ super.onResume(); if(game!=null){game.resumeTimers();game.onResume();} }
}
