package com.example.learnandroid;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private Button btnPlay;
    private Button btnStop;
    private Button btnPause;
    private Button btnResume;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        
        
        btnPlay = findViewById(R.id.btnPlay);
        btnStop = findViewById(R.id.btnStop);
        btnPause = findViewById(R.id.btnPause);
        btnResume = findViewById(R.id.btnResume);
        
        btnPlay.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
               
                Intent serviceIntent = new Intent(MainActivity.this, MyMusicService.class);
                serviceIntent.putExtra("action", "play");
                startService(serviceIntent);
                
                Toast.makeText(MainActivity.this, "Starting music", Toast.LENGTH_SHORT).show();
            }
        });
        
        btnStop.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                
                Intent serviceIntent = new Intent(MainActivity.this, MyMusicService.class);
                serviceIntent.putExtra("action", "stop");
                startService(serviceIntent);
                
                Toast.makeText(MainActivity.this, "Stopping music", Toast.LENGTH_SHORT).show();
            }
        });
        
        btnPause.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent serviceIntent = new Intent(MainActivity.this, MyMusicService.class);
                serviceIntent.putExtra("action", "pause");
                startService(serviceIntent);
                Toast.makeText(MainActivity.this, "Pausing music", Toast.LENGTH_SHORT).show();
            }
        });
        
        btnResume.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent serviceIntent = new Intent(MainActivity.this, MyMusicService.class);
                serviceIntent.putExtra("action", "resume");
                startService(serviceIntent);
                Toast.makeText(MainActivity.this, "Resuming music", Toast.LENGTH_SHORT).show();
            }
        });
    }
    
    @Override
    protected void onDestroy() {
        super.onDestroy();
        
        Intent serviceIntent = new Intent(this, MyMusicService.class);
        stopService(serviceIntent);
    }
}
