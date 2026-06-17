package ArrayList;
import java.util.*;

public class OttList implements Ott {

    ArrayList<String> watchlist = new ArrayList<>();

    boolean valid(String movie) {
        return movie != null && !movie.trim().isEmpty();
    }

    @Override
    public void addMovie(String movie) {

        if (!valid(movie)) {
            System.out.println("Invalid movie");
            return;
        }

        watchlist.add(movie);
    }

    @Override
    public void addMultiple(String[] movies) {

        for (String movie : movies) {

            if (valid(movie))
                watchlist.add(movie);
        }
    }

    @Override
    public void removeMovie(String movie) {

        if (watchlist.remove(movie))
            System.out.println("Removed");

        else
            System.out.println("Movie not found");
    }

    @Override
    public void replaceMovie(int position, String movie) {

        if (position < 0 || position >= watchlist.size()) {
            System.out.println("Invalid position");
            return;
        }

        watchlist.set(position, movie);
    }

    @Override
    public void displayMovies() {

        if (watchlist.isEmpty()) {
            System.out.println("Watchlist Empty");
            return;
        }

        for (String m : watchlist)
            System.out.println(m);
    }

    @Override
    public void reverseDisplay() {

        for (int i = watchlist.size() - 1; i >= 0; i--)
            System.out.println(watchlist.get(i));
    }

    @Override
    public void sortMovies() {

        Collections.sort(watchlist);

        displayMovies();
    }

    @Override
    public void startsWith(char ch) {

        for (String m : watchlist) {

            if (m.toLowerCase()
                    .startsWith(
                            String.valueOf(ch).toLowerCase()))

                System.out.println(m);
        }
    }

    @Override
    public void countKeyword(String keyword) {

        int count = 0;

        for (String m : watchlist) {

            if (m.toLowerCase()
                    .contains(keyword.toLowerCase()))
                count++;
        }

        System.out.println("Count = " + count);
    }

    @Override
    public void displayDuplicates() {

        HashSet<String> set = new HashSet<>();
        HashSet<String> dup = new HashSet<>();

        for (String m : watchlist) {

            if (!set.add(m))
                dup.add(m);
        }

        System.out.println(dup);
    }

    @Override
    public void removeDuplicates() {

        LinkedHashSet<String> set =
                new LinkedHashSet<>(watchlist);

        watchlist.clear();

        watchlist.addAll(set);
    }
}