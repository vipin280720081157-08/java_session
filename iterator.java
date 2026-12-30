import java.util.*;
public class iterator{
    public static void main(String[] args){
        ArrayList<String> students = new ArrayList<>();
        students.add("Ravi");
        students.add("Ragavan");
        students.add("Raju");
        students.add("Rajan");
        Iterator<String> itr = students.iterator();
        while(itr.hasNext()){
            String result = itr.next();
            if(result.equals("Raju")) {
                itr.remove();
            }
        }
        System.out.println(students);
    }
}