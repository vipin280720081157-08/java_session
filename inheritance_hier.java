class Animal {
    void eats() {
        System.out.println("Animals can eat"); 
    }
    void sound(){
        System.out.println("Animal can make sound");
    }
}

class Dog extends Animal {
    void bark(){
        System.out.println("Dogs makes sound by barking.. ");
    }
}

class Cat extends Animal{
    void meow(){
        System.out.println("Cat makes sound like Meoww");
    }
}
class inheritance_hier {
    public static void main(String[] args) {
        Dog d = new Dog();
        d.eats();
        d.sound();
        d.bark();
        Cat c = new Cat();
        c.eats();
        c.sound();
        c.meow();
    }
    
}