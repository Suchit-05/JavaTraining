package Spotify;

public class App {
    public static void main(String[] args) {
        Queue queue = new Queue();


        queue.addSong("Shape of you");
        queue.addSong("Believer");
        queue.addSong("See you again");
        
        queue.displayQueue();

        queue.PrintCurrentSong();

        queue.goBack();

        queue.goForward();

        queue.displayHistory();

        queue.displayQueue();

        queue.addSong("Let me love you");

        queue.displayQueue();

        queue.addNext("Perfect");

        queue.displayQueue();

        queue.removeSong("Let me love you");
        
        queue.displayQueue();

    }
}
