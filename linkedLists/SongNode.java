public class SongNode {
    private String title;
    private String artist;
    private SongNode next;
    private SongNode previous;
    public SongNode(String title, String artist) {
        this.title = title;
        this.artist = artist;
        this.next = null;
        this.previous = null;
    }
    
    public String getTitle() {
        return title;
    }
    
    public String getArtist() {
        return artist;
    }
    
    public SongNode getNext() {
        return next;
    }
    
    public SongNode getPrevious() {
        return previous;
    }
    
    public void setTitle(String title) {
        this.title = title;
    }
    
    public void setArtist(String artist) {
        this.artist = artist;
    }
    
    public void setNext(SongNode next) {
        this.next = next;
    }
    
    public void setPrevious(SongNode previous) {
        this.previous = previous;
    }
    
    @Override
    public String toString() {
        return title + " - " + artist;
    }
}