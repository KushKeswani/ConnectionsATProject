package LinkedList.Playlist;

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

    public void setTitle(String title) {
        this.title = title;
    }

    public String getArtist() {
        return artist;
    }

    public void setArtist(String artist) {
        this.artist = artist;
    }

    public SongNode getNext() {
        return next;
    }

    public void setNext(SongNode next) {
        this.next = next;
    }

    public SongNode getPrevious() {
        return previous;
    }

    public void setPrevious(SongNode previous) {
        this.previous = previous;
    }

    public String toString() {
        return "\"" + title + "\" by " + artist;
    }
}

