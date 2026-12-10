public class sum_5num {
    public static void main(String[] args){
        int i = 1;
        int sum = 0;
        while(i<6){
            sum+=i;
            i++;
        }
        IO.println("Sum = " + sum);
    }
}
