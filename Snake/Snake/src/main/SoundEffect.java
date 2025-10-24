package main;

import java.net.URL;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;

public class SoundEffect {
    Clip clip;
    URL soundURL[] = new URL[30];

    public SoundEffect() {

        soundURL[0] = getClass().getResource("/res/soundEffect/Cartoon Bite sound effect.wav");
        soundURL[1] = getClass().getResource("/res/soundEffect/Bonk Sound Effect.wav");
       
    }

    public void setFile(int i) {
        try {
                AudioInputStream ais = AudioSystem.getAudioInputStream(soundURL[i]);
                clip = AudioSystem.getClip();
                clip.open(ais);
                

        } catch (Exception e) {
            

        }
    }
    public void play() {

        clip.start();

    }
    public void lopp() {
        clip.loop(Clip.LOOP_CONTINUOUSLY);

    }
    public void stop() {
        clip.stop();

    }
}
