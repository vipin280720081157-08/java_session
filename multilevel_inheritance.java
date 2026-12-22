class Animal {
    void eats() {
        System.out.println("Animals can eat"); 
    }
    void sleep(){
        System.out.println("Animal can sleep");
    }
}

class Dog extends Animal {
    void bark(){
        System.out.println("Dog can bark ");
    }
}

class puppy extends Dog{
    void behaviour(){
        System.out.println("puppy can play and sleep");
    }
}
class multilevel_inheritance {
    public static void main(String[] args) {
        puppy d = new puppy();
        d.eats();
        d.sleep();
        d.bark();
        d.behaviour();
    }
    
}