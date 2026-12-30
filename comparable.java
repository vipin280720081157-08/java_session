import java.util.*;
class Student implements Comparable<Student>{
    int id;
    String name;
    int marks;

    Student(int id, String name, int marks){
        this.id = id;
        this.name=name;
        this.marks=marks;
    }
    public int compareTo(Student s){
        return this.marks - s.marks;
    }
}

public class comparable{
    public static void main(String[] args){
        ArrayList<Student> std = new ArrayList<>();
        std.add(new Student(101,"Abc",97));
        std.add(new Student(102,"Pqr",96));
        std.add(new Student(103,"Uvw",90));
        std.add(new Student(104,"Xyz",100));

        Collections.sort(std);
        System.out.println("Students sorted according to their marks");
        for (Student s:std){
            System.out.println(s.id+" "+s.name+" "+s.marks);

        }

    }
}
