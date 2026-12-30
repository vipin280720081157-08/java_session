import java.util.*;
public class hashsett {
    public static void main(String[] args){
        HashSet<String> course = new HashSet<>();
        course.add("Java");
        course.add("Java");
        course.add("Python");

        System.out.println(course);
        System.out.println(course.size());
        System.out.println(course.contains("Java"));
    }
}
