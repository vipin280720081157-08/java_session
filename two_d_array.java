import java.util.Scanner;
public class two_d_array {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        IO.print("Enter rows:");
        int r = sc.nextInt();
        IO.print("Enter columns:");
        int c = sc.nextInt();
        int [] [] arr = new int[r][c];
        for(int i = 0 ; i<r ; i++){
            for ( int j = 0 ; j < c ; j++){
                arr[i][j] = sc.nextInt();
            }
        }
        IO.println("2D Array");
        for ( int i = 0 ; i < r ; i++){
            for (int j = 0 ; j<c; j++){
                IO.print(arr[i][j] +" ");
            }
            IO.println();
        }
        sc.close();
    }
}
