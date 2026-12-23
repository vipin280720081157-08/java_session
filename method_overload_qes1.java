class calculatorr{
    void calculate(int m1, int m2, int m3){
        int total = m1+m2+m3;
        double avg = total / 3;
        System.out.println("Total of 3 subjects:" + total);
        System.out.println("Average of 3 subjects:" + avg);
    }

    void calculate(int m1 , int m2 , int m3 , int m4){
        int total = m1+m2+m3+m4;
        double avg = total / 4;
        System.out.println("Total of 4 subjects:" + total);
        System.out.println("Average of 4 subjects:" + avg);
    }

    void calculate(int m1 , int m2 , int m3 , int m4 , int m5){
        int total = m1+m2+m3+m4+m5;
        double avg = total / 5;
        System.out.println("Total of 5 subjects:" + total);
        System.out.println("Average of 5 subjects:" + avg);
    }

}

public class method_overload_qes1 {
    public static void main(String[] args){
        calculatorr s1 = new calculatorr();
        s1.calculate(90,98,100);
        s1.calculate(90,98,97,98);
        s1.calculate(90,98,70,60,91);
    }
}