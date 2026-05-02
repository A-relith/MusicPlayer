public class Song {
    private String title;
    private String filePath;
    
    public Song(String titleString, String filePathString) {
        this.title = titleString;
        this.filePath = filePathString;
    }
    
    public String getTitle() {
        return this.title;
    }
    public String getPath() {
        return this.filePath;
    }
} 