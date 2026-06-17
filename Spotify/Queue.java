package Spotify;
import java.util.LinkedList;
import java.util.List;
public class Queue {
    
    List<String> queue = new LinkedList<>();

    List<String> oldqueue = new LinkedList<>();

    // add song
    public void addSong(String song) {
        queue.addLast(song);
        oldqueue.clear();
        System.out.println(song + " added to the queue");
    }

    // goback
    void goBack() {
        if (queue.size() <= 1) {
            System.out.println("No previous song available");
        }

        String currentSong = queue.removeLast();
        oldqueue.addLast(currentSong);
        System.out.println("Now your current song is " + queue.getLast());
    }

    // goforward
    void goForward() {
        if (oldqueue.isEmpty()) {
            System.out.println("No forward song is available");
        }

        String song = oldqueue.removeLast();

        queue.addLast(song);

        System.out.println("Current song : " + queue.getLast());
    }

    // displayallhistory

    void displayHistory() {
        if (queue.isEmpty()) {
            System.out.println("No history available");
        }
        System.out.println("================Song History==============");
        for (String st : queue) {
            System.out.println(st);
        }
    }

    void PrintCurrentSong() {
        if (queue.isEmpty()) {
            System.out.println("No song is playing!!");
        }

        System.out.println("Your current song is : " + queue.getLast());

    }

    void displayQueue() {
        if (queue.isEmpty()) {
            System.out.println("No song in the queue!!");
        }
        System.out.println("================Song Queue==============");
        for (String st : queue) {
            System.out.println(st);
        }
        System.out.println("================Song Queue==============");
    }

    void addNext(String song) {
        if (queue.isEmpty()) {
            System.out.println("No song in the queue!!");
        }
        queue.add(1, song);
        System.out.println(song + " added to the next of the queue");
    }

    void removeSong(String song) {
        if (queue.isEmpty()) {
            System.out.println("No song in the queue!!");
        }
        if (queue.contains(song)) {
            queue.remove(song);
            System.out.println(song + " removed from the queue");
        } else {
            System.out.println(song + " is not in the queue!!");
        }
    }

    void removefirst() {
        if (queue.isEmpty()) {
            System.out.println("No song in the queue!!");
        }
        String song = queue.removeFirst();
        System.out.println(song + " removed from the queue");
    }




}
