public class constructor {
    String name ;
    int age;

    constructor() {
        name = "Vipin";
        age = 18;
    }

    void display(){
        System.out.println(name);
        System.out.println(age);
    }


}

public static void main(String[] args){
    constructor s1 = new constructor();
    s1.display();
    constructor s2 = new constructor();
    s2.name = "vipin1";
    s2.display();
}
