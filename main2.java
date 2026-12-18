class Studenttt{
    String name;
}
public class main2 {
    static void change(Studenttt s){
        s.name = "xyz";
    }
    public static void main(String[] args){
        Studenttt s1 = new Studenttt();
        s1.name = "ABC";
        System.out.println("Before method:" + s1.name);
        change(s1);
        System.out.println("After Method:" + s1.name);
    }
    
}