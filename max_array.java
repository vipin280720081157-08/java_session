import java.util.Scanner;
public class max_array {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter rows:");
        int r = sc.nextInt();
        System.out.print("Enter cols:");
        int c = sc.nextInt();
        int arr[][] = new int[r][c];
        System.out.println("Enter values:");
        for ( int i = 0 ; i<r ; i++){
            for ( int j = 0 ; j<c ; j++){
                arr[i][j] = sc.nextInt();
            }
        }
        int max = arr[0][0];
        int max2 = arr[0][0];
        for ( int i = 0 ; i <r; i++){
            for ( int j = 0 ; j<c ; j++){
                if(arr[i][j] > max){
                    max = arr[i][j];
                }
                
            }
        }
        for ( int i = 0 ; i <r; i++){
            for ( int j = 0 ; j<c ; j++){
                if(  arr[i][j] > max2 && arr[i][j] < max ){
                    max2 = arr[i][j];
                }
                
            }
        }


        
        System.out.println("largest element = " + max);
        System.out.println("second largest element = " + max2);
        sc.close();
    }
}
