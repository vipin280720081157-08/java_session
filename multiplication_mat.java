import java.util.Scanner;
public class multiplication_mat {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter rows for matrix 1:");
        int r1 = sc.nextInt();
        System.out.print("Enter colmns for matrix 1:");
        int c1 = sc.nextInt();
        System.out.print("Enter rows for matrix 2:");
        int r2 = sc.nextInt();
        System.out.print("Enter colmns for matrix 2:");
        int c2 = sc.nextInt();
        
        if ( c1 != r2){
            IO.println("Matrix Multiplication is not possible");
        }
        
        else{
            int [][] a = new int[r1][c1];
            int [][] b = new int[r2][c2];
            int [][] l = new int[r1][c2];
    
            System.out.println("enter values for  matrix 1:");
            for( int i = 0; i <r1; i++){
                for( int j = 0; j <c1; j++){
                    a[i][j] = sc.nextInt();
                }
            }
            System.out.println("enter values for  matrix 2:");
            for( int i = 0; i <r2; i++){
                for( int j = 0; j <c2; j++){
                    b[i][j] = sc.nextInt();
                }
            }
            System.out.println("multiplied matrix :");
            for( int i = 0; i <r1; i++){
                for( int j = 0; j <c2; j++){
                    l[i][j] = 0;
                    for (int k = 0 ; k<c1; k++){
                        l[i][j] += a[i][k] * b[k][j];
                    }
                }
            }
            for( int i = 0; i <r1; i++){
                for( int j = 0; j <c2; j++){
                    IO.print(l[i][j] + " ");
                }
                IO.println();
            }
            
        }
        sc.close();
        
    }
    

}
