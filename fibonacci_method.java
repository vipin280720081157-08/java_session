public class fibonacci_method {
    static int fibo(int n){
        
        if(n<=1){
            return n;
        }
        return fibo(n-1) + fibo(n-2);
    }
    public static void main(String[] args){
        int n = 4;
        for ( int i = 0 ; i<n ; i++){
            IO.print(fibo(i) +" ");
        }
    }
}
