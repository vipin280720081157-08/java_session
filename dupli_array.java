import java.util.Scanner;
public class dupli_array {
    public static void main( String[] args){
        Scanner sc = new Scanner(System.in);
        IO.println("Enter number of elements in array:");
        int n = sc.nextInt();
        System.out.println("Enter the values:");
        int arr[] = new int[n];
        for ( int i = 0 ; i <n ; i++){
            arr[i] = sc.nextInt();
        }
        int na[] = new int[n];
        for( int i = 0; i < n; i++){
            for ( int j = i+1 ; j<n ; j++){
                if ( arr[i] == arr[j]){
                    na[i] = arr[i];
                    
                }
                IO.print(na[i]);

            }
            
        }
        sc.close();

        
    }
}
