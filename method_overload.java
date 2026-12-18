public class method_overload {
    static int sub( int a , int b){
        return b -a;
    }
    static double sub( double a , double b){
        return b - a ;
    }

    public static void main(String[] args){
        System.out.println(sub( 10 , 20));
        System.out.println(sub( 10.0 , 20.1));
    }
}
