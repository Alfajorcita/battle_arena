package utils;

import javax.sound.sampled.*;
import java.io.File;
import java.io.IOException;

public class SoundFX {
    public static void gameOverSound() {

        try {
            File file = new File("resources/Gameover.wav");  //Skapa file-objekt som hittar ljudfilen
            AudioInputStream audioStream =  // Läser in ljudfilen
                    AudioSystem.getAudioInputStream(file);

            Clip clip = AudioSystem.getClip();
            clip.open(audioStream);
            clip.start();

            Thread.sleep(clip.getMicrosecondLength()/1000);

            clip.close();
            audioStream.close();

        } catch (UnsupportedAudioFileException | IOException
                 | LineUnavailableException | InterruptedException e) {
            System.out.println("Could not play sound.");
            e.printStackTrace();
        }
    }

    public static void winningSound() {
        try {
            File winFile = new File("resources/GameWin.wav");
            AudioInputStream audioStream =
                    AudioSystem.getAudioInputStream(winFile);

            Clip clip = AudioSystem.getClip();
            clip.open(audioStream);
            clip.start();

            Thread.sleep(clip.getMicrosecondLength()/1000);

            clip.close();
            audioStream.close();


        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException | InterruptedException e) {
            System.out.println("Could not play sound.");
            e.printStackTrace();
        }
    }
}








