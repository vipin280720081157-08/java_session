import java.util.*;
public class collectionsort {
    public static void main(String[] args){
        ArrayList <Integer> marks = new ArrayList<>();
        marks.add(85);
        marks.add(90);
        marks.add(70);


        Collections.sort(marks);
        System.out.println("Ascending order");
        System.out.println(marks);

        Collections.sort(marks , Collections.reverseOrder());
        System.out.println("Decending order");
        System.out.println(marks);
    }
}
