import java.util.Scanner;
public class threed_usr_arr {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        IO.print("Enter num of blocks:");
        int b = sc.nextInt();
        IO.print("Enter num of rows:");
        int r = sc.nextInt();
        IO.print("Enter num of columns:");
        int c = sc.nextInt();
        int [] [] [] arr = new int[b][r][c];
        for ( int i = 0 ; i < b; i++){
            for (int j = 0 ; j < r; j++){
                for (int k = 0 ; k<c; k++){
                    arr[i][j][k] = sc.nextInt(); 
                }
            }
        }
        IO.println("Array:");
        for ( int i = 0 ; i < b; i++){
            for (int j = 0 ; j < r; j++){
                for (int k = 0 ; k<c; k++){
                    IO.print(arr[i][j][k] + " "); 
                }
                IO.println();
            }
        }
        sc.close();
    }
}