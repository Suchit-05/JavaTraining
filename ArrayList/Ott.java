package ArrayList;

public interface Ott {

    void addMovie(String movie);

    void addMultiple(String[] movies);

    void removeMovie(String movie);

    void replaceMovie(int position, String movie);

    void displayMovies();

    void reverseDisplay();

    void sortMovies();

    void startsWith(char ch);

    void countKeyword(String keyword);

    void displayDuplicates();

    void removeDuplicates();
}
