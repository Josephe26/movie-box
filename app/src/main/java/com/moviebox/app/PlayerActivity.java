package com.moviebox.app;
import android.app.Activity;import android.net.Uri;import android.os.Bundle;import android.widget.*;
public class PlayerActivity extends Activity{
protected void onCreate(Bundle b){super.onCreate(b);
VideoView v=new VideoView(this);setContentView(v);
MediaController c=new MediaController(this);c.setAnchorView(v);v.setMediaController(c);
v.setVideoURI(Uri.parse(getIntent().getStringExtra("url")));v.requestFocus();v.start();}}
