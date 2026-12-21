class Student {
    private int marks = 90;
    public void displayMarks(){
        IO.println("Student marks:" + marks);
    }
}


public class encap {
    public static void main(String[] args){
        Student s1 = new Student();
        s1.displayMarks();
    }
}
