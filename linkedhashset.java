import java.util.*;
public class linkedhashset {
    public static void main(String[] args){
        LinkedHashSet<String> movie = new LinkedHashSet<>();
        movie.add("Master");
        movie.add("Dude");
        movie.add("Premalu");
        movie.add("Mollywood Times");
        movie.add("Dude");
        movie.add("Master");


        System.out.println(movie);
        System.out.println(movie.size());
        System.out.println(movie.contains("Dude"));
    }
}
