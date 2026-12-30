import java.util.*;
public class treeset {
    public static void main(String[] args){
        TreeSet <Integer> cost = new TreeSet<>();
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for( int i =0; i<n; i++){
            cost.add(sc.nextInt());
        }
        IO.println(cost);
        sc.close();

    }
}
