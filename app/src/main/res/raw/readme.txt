# Sample Audio File Placeholder

This is a placeholder file. To test the music service functionality, you need to add an actual audio file here.

## Instructions:
1. Add an audio file (MP3, WAV, etc.) to this directory
2. Rename it to `sample_audio.mp3` (or any format)
3. Update MyMusicService.java to use the actual file

## Example usage in MyMusicService.java:
```java
// Uncomment and modify these lines in playMusic() method:
mediaPlayer.setDataSource(getApplicationContext(), 
    Uri.parse("android.resource://" + getPackageName() + "/" + R.raw.sample_audio));
mediaPlayer.prepare();
mediaPlayer.start();
```

## Note:
- The service is currently set up to log actions but won't play actual audio without a real file
- Check Logcat for service lifecycle messages
- Service will start/stop properly even without audio file

## Resource Naming Rules:
- File names must contain only lowercase a-z, 0-9, or underscore
- Examples: sample_audio.mp3, test_sound.wav, music_file.mp3
- Avoid: README.txt, SampleAudio.mp3, test-sound.wav
