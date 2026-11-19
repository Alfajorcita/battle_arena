package Main;

import javax.sound.sampled.*;
import java.io.File;
import java.io.IOException;

public class SoundFX {
    public static void gameOverSound() {

        try {
            File file = new File("Gameover.wav");  //Skapa file-objekt som hittar ljudfilen
            AudioInputStream audioStream =  // Läser in ljudfilen
                    AudioSystem.getAudioInputStream(file);

            Clip clip = AudioSystem.getClip(); // Skapar en ljudspelare med Clip

            clip.open(audioStream);   // // Läser in ljudet i klippet.

            clip.start();   // Startar ljudet

            Thread.sleep(clip.getMicrosecondLength()/1000);
            //Pausar koden/tråden lika länge som ljudfilen längd så den hinner spelas upp, utan den spelas inte ljudfilen då programmet hinner stängas av.
            //getmicrosecondlengt hämtar hur lång ljudfilen är och delar på 1000 för milisek.

            clip.close();  // Stänger klippet och ljudströmmen.
            audioStream.close();

        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {
            System.out.println("Could not play sound.");
            e.printStackTrace();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }


    public static void winningSound() {
        try {
            File winFile = new File("GameWin.wav");
            AudioInputStream audioStream =
                    AudioSystem.getAudioInputStream(winFile);

            Clip clip = AudioSystem.getClip();

            clip.open(audioStream);

            clip.start();

            Thread.sleep(clip.getMicrosecondLength()/1000);

            clip.close();
            audioStream.close();


        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {
            System.out.println("Could not play sound.");
            e.printStackTrace();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

}








