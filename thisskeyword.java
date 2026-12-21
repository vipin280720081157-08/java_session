class Student {
    String name;
    int age;
    String dept;
    Student(String name , int age){
        this.name = name;
        this.age = age;
    }
    

    void display(){
        System.out.println(name);
        System.out.println(age);
       
    }


}


public class thisskeyword{
    public static void main(String[] args){
    
    Student s1 = new Student ("XYZ" , 18);
    s1.display();
    }
    
}
