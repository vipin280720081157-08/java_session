import java.util.*;

public class collection_list {
    public static void main(String[] args){
        List<String> list = new ArrayList<>();

        list.add("Coffee");
        list.add("Ice Cream");
        list.add("Rice");
        list.add("Milk");
        list.add("Apples");
        list.add("Eggs");

        System.out.println("Initial List:" + list);

        list.set(3, "Ghee");
        System.out.println("After update:" + list);

        System.out.println(list.contains("Ice Cream"));

        list.remove(3);
        System.out.println(list);
    }
}
