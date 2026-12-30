package hw;
import java.util.*;

public class MovieWatchlist {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        List<String> movies = new ArrayList<>();

        movies.add("Vikram");
        movies.add("Jailer");
        movies.add("Leo");
        movies.add("Master");

        System.out.println("Initial Watchlist: " + movies);

        // Add movie at a position
        System.out.print("Enter position: ");
        int pos = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter new movie: ");
        String movie = sc.nextLine();

        try {
            movies.add(pos, movie);
        }
        catch (IndexOutOfBoundsException e) {
            System.out.println("Invalid position!");
        }

        System.out.println("After adding: " + movies);

        // Remove movie by name
        System.out.print("Enter movie to remove: ");
        String remove = sc.nextLine();

        if (movies.remove(remove)) {
            System.out.println("Movie removed.");
        }
        else {
            System.out.println("Movie not found.");
        }

        // Check movie using contains()
        System.out.print("Enter movie to search: ");
        String search = sc.nextLine();

        if (movies.contains(search)) {
            System.out.println("Movie is present.");
        }
        else {
            System.out.println("Movie is not present.");
        }

        // Display movie using get()
        System.out.print("Enter index to display: ");
        int index = sc.nextInt();

        try {
            System.out.println("Movie: " + movies.get(index));
        }
        catch (IndexOutOfBoundsException e) {
            System.out.println("Invalid index!");
        }

        // Sort movies
        Collections.sort(movies);

        System.out.println("Sorted Watchlist: " + movies);

        // Final display
        System.out.println("Final Watchlist: " + movies);
        System.out.println("Total Movies: " + movies.size());

        sc.close();
    }
}
