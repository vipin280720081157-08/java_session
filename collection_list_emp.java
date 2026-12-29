import java.util.*;
public class collection_list_emp {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        ArrayList<Double> salary = new ArrayList<>();
        int n = 5;
        for (int i = 0 ; i < n ; i++){
            double s = sc.nextDouble();
            salary.add(s);
        }

        System.out.println("Employee Salaries: "+ salary);
        System.out.println("Employee Salary count: "+ salary.size());
        System.out.println("does salry 25000 exists? "+ salary.contains(25000.0));
    }
}
