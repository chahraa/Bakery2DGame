
package game;

import javax.sound.sampled.*;
import java.io.File;
import java.io.IOException;
import java.net.URL;

/**
 * The SoundController class handles background music and sound effects for the game.
 */
public class SoundController {
    private Clip clip;

    /**
     * Plays a sound file. Can loop the sound continuously or play it once.
     *
     * @param soundFile Path to the sound file.
     * @param loop True to loop continuously, false to play once.
     */
    public void playSound(String soundFile, boolean loop) {
        try {
            File audioFile = new File(soundFile);
            AudioInputStream audioIn = AudioSystem.getAudioInputStream(audioFile);
            clip = AudioSystem.getClip();
            clip.open(audioIn);
            if (loop) {
                clip.loop(Clip.LOOP_CONTINUOUSLY);
            } else {
                clip.start();
            }
        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {
            e.printStackTrace();
        }
    }
    /**
     * Plays a short sound effect once without looping.
     *
     * @param soundFile Path to the sound file.
     */
    public void playabit(String soundFile) {
        try {
            File audioFile = new File(soundFile);
            AudioInputStream audioIn = AudioSystem.getAudioInputStream(audioFile);
            clip = AudioSystem.getClip();
            clip.open(audioIn);
            clip.start(); // just start it, no looping
        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {
            e.printStackTrace();
        }
    }

    /**
     * Stops the currently playing sound, if any.
     */
    public void stopSound() {
        if (clip != null && clip.isRunning()) {
            clip.stop();
        }
    }
}
