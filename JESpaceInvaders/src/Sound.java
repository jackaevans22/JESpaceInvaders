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


import javax.swing.*;
import javax.sound.sampled.*;
import java.io.*;

public class Sound
{
    private Clip musicClip;

    // Original method for sound effects
    public void playmusic(String musicfile) {
        File soundFile = new File(musicfile);
        try {
            Clip clip = AudioSystem.getClip();
            AudioInputStream inputStream =
                AudioSystem.getAudioInputStream(soundFile);
            clip.open(inputStream);
            clip.start();
        }
        catch(Exception e)
        {
            System.out.println(e);
        }
    }

    // Separate method for background music
    public void playBackgroundMusic(String musicfile) {
        try {
            if(musicClip != null) {
                musicClip.stop();
                musicClip.close();
            }

            File soundFile = new File(musicfile);
            AudioInputStream inputStream =
                AudioSystem.getAudioInputStream(soundFile);

            musicClip = AudioSystem.getClip();
            musicClip.open(inputStream);
            musicClip.loop(Clip.LOOP_CONTINUOUSLY);
            musicClip.start();
        }
        catch(Exception e) {
            System.out.println(e);
        }
    }
}
