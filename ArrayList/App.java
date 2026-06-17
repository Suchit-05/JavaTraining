package ArrayList;
public class App {

    public static void main(String[] args) {

        OttList wm =
                new OttList();

        wm.addMovie("Naruto");

        wm.addMovie("Money Heist");

        wm.addMovie("Naruto");

        wm.addMultiple(
                new String[] {
                        "Dark",
                        "Breaking Bad",
                        ""
                });

        System.out.println("\nAll Movies");

        wm.displayMovies();

        System.out.println("\nReverse");

        wm.reverseDisplay();

        System.out.println("\nSorted");

        wm.sortMovies();

        System.out.println("\nStarts With N");

        wm.startsWith('N');

        System.out.println("\nKeyword ar");

        wm.countKeyword("ar");

        System.out.println("\nDuplicates");

        wm.displayDuplicates();

        wm.removeDuplicates();

        System.out.println("\nAfter Removing Duplicates");

        wm.displayMovies();

        wm.replaceMovie(1, "Attack On Titan");

        System.out.println("\nAfter Replace");

        wm.displayMovies();

        wm.removeMovie("Dark");

        System.out.println("\nAfter Remove");

        wm.displayMovies();
    }
}