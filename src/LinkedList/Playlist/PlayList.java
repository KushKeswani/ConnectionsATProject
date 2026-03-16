package LinkedList.Playlist;
//NAME KUSH KESWANI
//11/20/25
// Project PLayList 
import java.util.Random;

public class PlayList {
    private SongNode head;
    private SongNode tail;

    public PlayList() {
        this.head = null;
        this.tail = null;
    }

    public void addSong(String title, String artist) {
        SongNode newNode = new SongNode(title, artist);
        if (head == null) {
            head = newNode;
            tail = newNode;
            return;
        } tail.setNext(newNode);
        newNode.setPrevious(tail);
        tail = newNode;
    }

    public int count() {
        int counter = 0;
        SongNode current = head;
        while (current != null) {
            counter++;
            current = current.getNext();
        }
        return counter;
    }

    public void displayPlayList() {
        if (head == null) {
            System.out.println("Playlist is empty.");
            return;
        }

        System.out.println("Current Playlist:");
        SongNode current = head;
        int position = 1;
        while (current != null) {
            System.out.println(position + ". " + current);
            position++;
            current = current.getNext();
        }
    }

    public void removeSong(String title) {
        if (head == null) {
            System.out.println("Playlist is empty. Nothing to remove.");
            return;
        }

        SongNode current = head;
        while (current != null && !current.getTitle().equalsIgnoreCase(title)) {
            current = current.getNext();
        }

        if (current == null) {
            System.out.println("Song titled \"" + title + "\" not found.");
            return;
        }

        SongNode previousNode = current.getPrevious();
        SongNode nextNode = current.getNext();

        if (previousNode != null) {
            previousNode.setNext(nextNode);
        } else {
            head = nextNode;
        }

        if (nextNode != null) {
            nextNode.setPrevious(previousNode);
        } else {
            tail = previousNode;
        }

        System.out.println("Removed: " + current);
    }

    public void shuffle() {
        if (head == null || head.getNext() == null) {
            System.out.println("Playlist has fewer than 2 songs. Nothing to shuffle.");
            return;
        }

        int size = count();
        Random random = new Random();
        SongNode current = head;

        for (int i = 0; i < size - 1 && current != null; i++) {
            int swapIndex = i + random.nextInt(size - i);
            SongNode swapNode = head;
            for (int j = 0; j < swapIndex && swapNode != null; j++) {
                swapNode = swapNode.getNext();
            }

            if (swapNode != null && swapNode != current) {
                String tempTitle = current.getTitle();
                String tempArtist = current.getArtist();

                current.setTitle(swapNode.getTitle());
                current.setArtist(swapNode.getArtist());

                swapNode.setTitle(tempTitle);
                swapNode.setArtist(tempArtist);
            }
            current = current.getNext();
        }

        System.out.println("Playlist shuffled.");
    }

    public static void main(String args[]){
        PlayList list = new PlayList();

        list.addSong("90210", "Travis Scott");
        list.addSong("SDP Interlude", "Travis Scott");
        list.addSong("Bille Jean", "MJ");
        list.addSong("Vienna", "Billy Joel");
        list.addSong("AUTO", "IHasFins");
        list.addSong("Lose yourself", "Eminem");

        System.out.println("After adding songs");
        list.displayPlayList();
        System.out.println("Total songs: " + list.count());

        System.out.println("\nAfter removing 'AUTO'");
        list.removeSong("AUTO");
        list.displayPlayList();
        System.out.println("Total songs: " + list.count());

        System.out.println("\n Attempting to remove a missing song");
        list.removeSong("Song That Does Not Exist");

        System.out.println("\n--- After shuffling ---");
        list.shuffle();
        list.displayPlayList();
    }





}

