class emp {
    int emp_id = 101;
    String name = "vipin";
    int salary = 10000;

   
    void displayDetails(){
        System.out.println(emp_id);
        System.out.println(name);
        System.out.println(salary);
    }
}

class dev extends emp{

}

public class inheritance_eg{
    public static void main(String[] args){
        dev e1 = new dev();
        e1.displayDetails();
    }
}