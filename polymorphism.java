class calculator {
    void add(int a, int b){
        System.out.println(a + b);
    }    
    void add(int a, int b, int c){
        System.out.println(a + b + c);
    }
    void add(double a, double b){
        System.out.println(a + b);
    }
    void add(int a, double b){
        System.out.println(a + b);
         
    }
    void add(double a, int b){
        System.out.println(a + b);
    
    }
}
public class polymorphism{
    public static void main(String[] args){
        calculator c = new calculator();
        c.add(10,20);
        c.add(10,3,5);
        c.add(20,50);
        c.add(45,60);
        c.add(1,5);
        
    }
}