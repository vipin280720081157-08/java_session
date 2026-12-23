class Animal {
    void sound(){
        System.out.println("Animal makes a sound");
    }
    
}
class Dog extends Animal{
    void sound(){
        System.out.println("Dog barks");
    }
}
class cat extends Animal{
    void sound(){
        System.out.println("Cat meows");
    }
}
public class polymorphism1{
    public static void main(String[] args){
        Dog d = new Dog();
        d.sound();
        cat c = new cat();
        c.sound();
    }
}
