/*import javax.swing.*;
import javax.sound.sampled.*;
import java.io.*;

public class Sound
{
	public void playmusic(String musicfile) {
		File soundFile = new File(musicfile);
		try {
			Clip clip = AudioSystem.getClip();
			AudioInputStream inputStream= AudioSystem.getAudioInputStream(soundFile);
			clip.open(inputStream);
			//clip.loop(clip.LOOP_CONTINUOUSLY);
			clip.start();
		}
	catch(Exception e)
		{
		System.out.println(e);
		}
	}
}*/

import javax.sound.sampled.*;
import java.io.*;

public class Sound
{
    private Clip musicClip;

    // Sound effects: play independently
    public void playmusic(String musicfile) {
        try {
            Clip clip = AudioSystem.getClip();
            AudioInputStream inputStream =
                AudioSystem.getAudioInputStream(new File(musicfile));

            clip.open(inputStream);
            clip.start();
        }
        catch(Exception e) {
            System.out.println(e);
        }
    }

    // Stop whichever background music is currently playing
    public void stopBackgroundMusic() {
        if(musicClip != null) {
            musicClip.stop();
            musicClip.close();
            musicClip = null;
        }
    }

    // Start background music from the beginning
    public void playBackgroundMusic(String musicfile) {
        try {
            stopBackgroundMusic();

            musicClip = AudioSystem.getClip();
            AudioInputStream inputStream =
                AudioSystem.getAudioInputStream(new File(musicfile));

            musicClip.open(inputStream);
            musicClip.loop(Clip.LOOP_CONTINUOUSLY);
            musicClip.start();
        }
        catch(Exception e) {
            System.out.println(e);
        }
    }

    // Start music 2 seconds in
    public void playWinMusic(String musicfile) {
        playMusicFromPosition(musicfile, 2_000_000);
    }

    // Start music 3 seconds in
    public void playStartMusic(String musicfile) {
        playMusicFromPosition(musicfile, 3_000_000);
    }

    private void playMusicFromPosition(String musicfile, long position) {
        try {
            stopBackgroundMusic();

            musicClip = AudioSystem.getClip();
            AudioInputStream inputStream =
                AudioSystem.getAudioInputStream(new File(musicfile));

            musicClip.open(inputStream);
            musicClip.setMicrosecondPosition(position);
            musicClip.start();
        }
        catch(Exception e) {
            System.out.println(e);
        }
    }
}
