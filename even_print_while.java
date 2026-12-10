public class even_print_while {
    public static void main(String[] args){
        int i = 1;
        while(i<=20){
            if(i%2 == 0){
                IO.println(i);
            }
            i++;
        }
    }
}
