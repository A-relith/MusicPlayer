import java.io.File;
import java.util.ArrayList;

public class Navigation {
    // this class is for navigating music position and uhh loading music from folder
    private ArrayList<Song> songList = new ArrayList<>();
    private int currentTrack = 0;
    
    public void readFolder(String folderPath) {
        File folder = new File(folderPath);
        File[] listOfFiles = folder.listFiles();
        
        if (listOfFiles != null) {
            for(File getFile : listOfFiles) {
                if (getFile.isFile() && getFile.getName().endsWith(".wav")) {
                    Song song = new Song(getFile.getName(), getFile.getAbsolutePath());
                    songList.add(song);
                }
            }
        }
    }
    ArrayList<String> list = new ArrayList<>();

    public int getSize() {
        return songList.size();
    }

    public Song getSong(int songIndex) {
        if (songIndex >= 0 && songIndex < songList.size()) {
            return songList.get(songIndex);
        }
        return null;
    }

    public Song nextSong() {
        currentTrack++;
        Song next = getSong(currentTrack);
        if (next == null) {
            currentTrack = 0;
            next = getSong(currentTrack);
        }
        return next;
    }

    public Song previousSong() {
        if (currentTrack <= 0) {
            currentTrack = getSize();
        }
        currentTrack--;
        return getSong(currentTrack);
    }

    public void setTrack(int index) {
        currentTrack = index;
    }

    public int getCurrentTrack() {
        return currentTrack;
    }

    public Song getCurrentSong() {
        return getSong(currentTrack);
    }
}