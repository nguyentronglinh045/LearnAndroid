package com.example.learnandroid;

import android.app.Service;
import android.content.Intent;
import android.media.MediaPlayer;
import android.os.IBinder;
import android.util.Log;

/**
 * Music Service for playing audio files
 * This service handles MediaPlayer operations
 */
public class MyMusicService extends Service {
    
    private static final String TAG = "MyMusicService";
    private MediaPlayer mediaPlayer;
    
    @Override
    public void onCreate() {
        super.onCreate();
        Log.d(TAG, "Service created");
        
        // Initialize MediaPlayer with proper settings
        mediaPlayer = new MediaPlayer();
        
        // Set audio attributes to ensure normal playback speed
        try {
            mediaPlayer.setAudioStreamType(android.media.AudioManager.STREAM_MUSIC);
            mediaPlayer.setVolume(1.0f, 1.0f); // Set volume to normal
        } catch (Exception e) {
            Log.e(TAG, "Error setting MediaPlayer attributes: " + e.getMessage());
        }
    }
    
    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        Log.d(TAG, "Service started");
        
        if (intent != null) {
            String action = intent.getStringExtra("action");
            
            if ("play".equals(action)) {
                playMusic();
            } else if ("stop".equals(action)) {
                stopMusic();
            } else if ("pause".equals(action)) {
                pauseMusic();
            } else if ("resume".equals(action)) {
                resumeMusic();
            }
        }
        
        // Return START_STICKY to restart service if killed
        return START_STICKY;
    }
    
    @Override
    public void onDestroy() {
        super.onDestroy();
        Log.d(TAG, "Service destroyed");
        
        // Release MediaPlayer resources
        if (mediaPlayer != null) {
            if (mediaPlayer.isPlaying()) {
                mediaPlayer.stop();
            }
            mediaPlayer.release();
            mediaPlayer = null;
        }
    }
    
    @Override
    public IBinder onBind(Intent intent) {
        // Return null because this is a started service, not bound service
        return null;
    }
    
    /**
     * Start playing music
     */
    private void playMusic() {
        try {
            Log.d(TAG, "Attempting to play music");
            
            // Stop and reset MediaPlayer first to avoid double speed
            if (mediaPlayer != null) {
                if (mediaPlayer.isPlaying()) {
                    mediaPlayer.stop();
                }
                mediaPlayer.reset();
            }
            
            // Set data source to music.mp3 file in raw folder
            try {
                mediaPlayer.setDataSource(getApplicationContext(), 
                    android.net.Uri.parse("android.resource://" + getPackageName() + "/" + R.raw.music));
                mediaPlayer.prepare();
                mediaPlayer.start();
                Log.d(TAG, "Music started successfully - playing music.mp3");
            } catch (Exception e) {
                Log.e(TAG, "Error setting data source: " + e.getMessage());
                Log.d(TAG, "Make sure music.mp3 is in res/raw/ folder");
            }
        } catch (Exception e) {
            Log.e(TAG, "Error playing music: " + e.getMessage());
        }
    }
    
    /**
     * Stop playing music
     */
    private void stopMusic() {
        try {
            if (mediaPlayer != null && mediaPlayer.isPlaying()) {
                mediaPlayer.stop();
                mediaPlayer.reset(); // Reset to prepare for next use
                Log.d(TAG, "Music stopped");
            }
        } catch (Exception e) {
            Log.e(TAG, "Error stopping music: " + e.getMessage());
        }
    }

    private void pauseMusic() {
        try {
            if (mediaPlayer != null && mediaPlayer.isPlaying()) {
                mediaPlayer.pause();

                Log.d(TAG, "Music pause");
            }
        } catch (Exception e) {
            Log.e(TAG, "Error stopping music: " + e.getMessage());
        }
    }
    private void resumeMusic() {
        try {
            if (mediaPlayer != null && !mediaPlayer.isPlaying()) {
                mediaPlayer.start();
                Log.d(TAG, "Music resumed");
            }
        } catch (Exception e) {
            Log.e(TAG, "Error resuming music: " + e.getMessage());
        }
    }
}
