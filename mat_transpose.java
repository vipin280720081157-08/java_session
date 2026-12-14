import java.util.Scanner;
public class mat_transpose {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter rows:");
        int r = sc.nextInt();
         System.out.print("Enter colmns:");
        int c = sc.nextInt();
        int [][] a = new int[r][c];
        int [][] b = new int[r][c];
        
        System.out.println("enter values for  matrix :");
        for( int i = 0; i <r; i++){
            for( int j = 0; j <c; j++){
                a[i][j] = sc.nextInt();
            }
        }
        
        System.out.println("Transpose matrix :");
        for( int i = 0; i <r; i++){
            for( int j = 0; j <c; j++){
                b[j][i] = a[i][j] ;
            }
        }
        for( int i = 0; i <c; i++){
            for( int j = 0; j <r; j++){
                System.out.print(b[i][j]);
            }
            System.out.println();
        }
        

    }
    

}
