package com.moviebox.app;
import android.app.Activity;import android.net.Uri;import android.os.Bundle;import android.widget.Toast;
import androidx.media3.common.*;import androidx.media3.exoplayer.ExoPlayer;import androidx.media3.ui.PlayerView;
public class PlayerActivity extends Activity{
ExoPlayer p;
protected void onCreate(Bundle b){super.onCreate(b);
PlayerView v=new PlayerView(this);setContentView(v);
p=new ExoPlayer.Builder(this).build();v.setPlayer(p);
p.addListener(new Player.Listener(){public void onPlayerError(PlaybackException e){Toast.makeText(PlayerActivity.this,"Error: "+e.getMessage(),Toast.LENGTH_LONG).show();}});
p.setMediaItem(MediaItem.fromUri(Uri.parse(getIntent().getStringExtra("url"))));
p.prepare();p.play();}
protected void onDestroy(){super.onDestroy();if(p!=null)p.release();}}
