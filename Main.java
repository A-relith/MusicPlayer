import java.util.Random;
import java.util.Scanner;
import java.util.Timer;
import java.util.TimerTask;

public class Main {
    static Random rd = new Random();
    static final String MUSIC_FOLDER_PATH = System.getProperty("user.home") + "/Music";

    private static void loadAndPlaySong(MediaPlayer mediaMusicPlayer, 
                                        Song song, 
                                        String[] status, 
                                        boolean[] looping, 
                                        Navigation myPlaylist,
                                        int amountOfTracks) {
                                        
        mediaMusicPlayer.stop();
        mediaMusicPlayer.loadSong(song.getPath());
        mediaMusicPlayer.play();
        status[0] = "[Playing]";
        // shit i havent commented atall, where do i even start
    }

    public static void main(String[] args) {
        // am lazy to comment all ts shit brochacho
        MediaPlayer mediaMusicPlayer = new MediaPlayer();
        Navigation Navigation = new Navigation();

        Navigation.readFolder(MUSIC_FOLDER_PATH);
        boolean autoQueue[] = {true}; // why do i have to use [] for almost all variable now ?? 
        String[] status = {"[Playing]"}; // Playing for JP: 遊ぶ | used to have one for jp cuz im a weeb
        boolean[] looping = {false};

        Song[] currentSong = { Navigation.getCurrentSong() };
        
        Timer loopTimer = new Timer();
        // checks for when finished song?? and alot of thing
        loopTimer.scheduleAtFixedRate(new TimerTask() {
            public void run() {
                
                if (looping[0] && mediaMusicPlayer.isFinished()) { 
                    mediaMusicPlayer.restart(); // this is for looping
                    mediaMusicPlayer.play();
                    autoQueue[0] = false; 
                }
                
                else if (mediaMusicPlayer.isFinished() && autoQueue[0] && !looping[0]) { // this is auto queue
                    Song nextSong = Navigation.nextSong();
                    autoQueue[0] = true;
                    if (nextSong != null) { // if next song is null (dont exist) it uh idfk, stops ye
                        currentSong[0] = nextSong;
                        loadAndPlaySong(mediaMusicPlayer, currentSong[0], status, looping, Navigation, Navigation.getSize());
                        // tui update 
                        for (int i = 0; i < 100; i++) System.out.println();
                        String title = currentSong[0].getTitle();
                        String titleNoExtension = title.substring(0, title.lastIndexOf("."));
                        TUI.drawUI(   
                            Navigation.getCurrentTrack() + 1 + ". " + titleNoExtension,
                            status[0],
                            looping[0],
                            Navigation.getSize()
                        );
                    }
                }
            }
        }, 0, 1500); // why?? probably to avoid skip idfk, if its too little it js skips alot of song

        if (currentSong[0] != null) {
            mediaMusicPlayer.loadSong(currentSong[0].getPath());
        }
        else {
            System.out.println("Download some song bro 🫩");
        }

        try(Scanner scanner = new Scanner(System.in)) {
            String userRespond = " ";
            mediaMusicPlayer.play();

            while(!userRespond.equalsIgnoreCase("Q")) {
                
                String title = currentSong[0].getTitle();
                String titleNoExtension = title.substring(0, title.lastIndexOf("."));

                TUI.drawUI(   
                    Navigation.getCurrentTrack() + 1 + ". " + titleNoExtension,
                    status[0],
                    looping[0],
                    Navigation.getSize()
                );

                userRespond = scanner.nextLine().toUpperCase();
                for (int i = 0; i < 100; i++) System.out.println();

                for (int i = 0; i < Navigation.getSize(); i++) {
                    if (userRespond.equals(String.valueOf(i + 1))) {
                        Navigation.setTrack(i);
                        currentSong[0] = Navigation.getCurrentSong();
                        loadAndPlaySong(mediaMusicPlayer, currentSong[0], status, looping, Navigation, Navigation.getSize() );
                    }  
                }
                if (userRespond.equals("P")) {
                    mediaMusicPlayer.play();
                    status[0] = "[Playing]"; // Playing for JP : 遊ぶ
                }
                else if (userRespond.equals("S")) {
                    mediaMusicPlayer.stop();
                    status[0] = "[Stopped]"; // Stopped for JP: 停止しました
                }
                else if (userRespond.equals("R")) {
                    mediaMusicPlayer.restart();
                }
                else if (userRespond.equals("Q")) {
                    mediaMusicPlayer.close();
                    loopTimer.cancel();
                }
                else if (userRespond.equals(">>") || userRespond.equals(">")) {
                    mediaMusicPlayer.forward();
                }
                else if (userRespond.equals("<<") || userRespond.equals("<")) {
                    mediaMusicPlayer.backward();
                }
                else if (userRespond.equals(">|")) {
                    Song nextSong = Navigation.nextSong();
                    currentSong[0] = nextSong;
                    loadAndPlaySong(mediaMusicPlayer, currentSong[0], status, looping, Navigation, Navigation.getSize() );
                
                }
                else if (userRespond.equals("|<")) {
                    Song prevSong = Navigation.previousSong();
                    currentSong[0] = prevSong;
                    loadAndPlaySong(mediaMusicPlayer, currentSong[0], status, looping, Navigation, Navigation.getSize());
                    
                }
                else if (userRespond.equals("?")) {
                    if (Navigation.getSize() > 0) {
                        Navigation.setTrack(rd.nextInt(Navigation.getSize()));
                        currentSong[0] = Navigation.getCurrentSong();
                        loadAndPlaySong(mediaMusicPlayer, currentSong[0], status, looping, Navigation, Navigation.getSize());
                    }
                }
                else if (userRespond.equals("L")) {
                    looping[0] = !looping[0];
                    autoQueue[0] = !looping[0]; 
                }
                // make volume
                else if (userRespond.equals("+")) {
                    mediaMusicPlayer.increaseVolume();
                }
                else if (userRespond.equals("-")) {
                    mediaMusicPlayer.decreaseVolume();
                }
            }
        }
        finally {
            System.out.println("Gud bay <3");
        }
    }
}