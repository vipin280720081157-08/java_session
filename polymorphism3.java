class emp1{
    void calculatebonus(double salary){
        System.out.println("Bonus 10%");
        double bonus = salary * (0.10);
        double total = salary + bonus;
        System.out.println("Final salary:" + total);
    }
}

class Manager extends emp1{
    @Override
    void calculatebonus(double salary){
        System.out.println("Bonus 15%");
        double bonus = salary * (0.15);
        double total = salary + bonus;
        System.out.println("Final salary:" + total);
    }
}



public class polymorphism3 {
    public static void main(String[] args){
        Manager m = new Manager();
        m.calculatebonus(12000.00);
    }
}
