class Student {
    String name;
    int age;
    String dept;
    Student(){
        name = "Vipin";
        age = 18;
    }
    Student(String n){
        name = n;
    }
    Student(String n , int a){
        name = n;
        age = a;
    }

    Student(String n , int a , String d){
        name = n;
        age = a;
        dept = d;
    }

    void display(){
        System.out.println(name);
        System.out.println(age);
        System.out.println(dept);

    }




}


public static void main(String[] args){
    Student s1 = new Student();
    Student s2 = new Student("ABC");
    Student s3 = new Student("XYZ" , 18);
    Student s4 = new Student("A" , 12, "ai");

    s1.display();
    s2.display();
    s3.display();
    s4.display();
}
