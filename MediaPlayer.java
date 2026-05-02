import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.FloatControl;

import java.io.File;

public class MediaPlayer {
    private Clip clip;
    private AudioInputStream AudioInputStream;
    private FloatControl gainControl;
    float currentVol = 0.0f;
    Navigation playlist = new Navigation();
    public void loadSong(String filePath) {

        try { // OH IT TRY TS FIRST
            if (clip != null) {
                clip.stop();
                clip.close(); 
            }
            if (AudioInputStream != null) {
                AudioInputStream.close();
            }
        
        File file = new File(filePath);
        AudioInputStream = AudioSystem.getAudioInputStream(file);
        clip = AudioSystem.getClip();
        clip.open(AudioInputStream);
        try { //idfk how i come up with this, chatgpt cant even explain it 
            gainControl = (FloatControl) clip.getControl(FloatControl.Type.MASTER_GAIN); // THEN THIS AFTER FIRST COULD CATCH??
            gainControl.setValue(currentVol);
        } 
        catch (Exception ignored) { // really not necessary???
        }
    } catch (Exception e) {
        System.out.println("Error loading: " + e.getMessage());
    }
}

    //MAIN
    public void play() {
        if (clip != null) {
            clip.start();
        }
    }
    public void stop() {
        clip.stop();
    }
    public void restart() {
        clip.setMicrosecondPosition(0);
    }
    public void close() {
        clip.close();
    }

    // MISC
    public boolean isFinished() {
        if (clip == null) return false;
        return clip.getMicrosecondPosition() >= clip.getMicrosecondLength();  
    }
    
    //TIME
    public void forward() {
        clip.setMicrosecondPosition((clip.getMicrosecondPosition() + 5000000));
    }
    public void backward() {
        clip.setMicrosecondPosition((clip.getMicrosecondPosition() - 5000000));
    }
    
    //VOLUME
    // lowk ai help ts for me cuz idk, trust me bro, this whole thing is NOT copy pasted, i js ask the big GPT for help on specific part
    public void increaseVolume() {
        if (clip != null) {
            currentVol = gainControl.getValue() + 5.0f; 
            currentVol = Math.min(currentVol, 6.0f); // i dont even know what Math.min is
            gainControl.setValue(currentVol); 
    
        }
    }
    public void decreaseVolume() {
        if (clip != null) {
            currentVol = gainControl.getValue();
            currentVol = Math.max(currentVol - 5.0f, -80.0f); // i dont even know what Math.max is, fucking karl marx?
            gainControl.setValue(currentVol);
        }
    }
    
    
}
