import java.util.Scanner;
public class sub_arr {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter rows:");
        int r = sc.nextInt();
         System.out.print("Enter colmns:");
        int c = sc.nextInt();
        int [][] a = new int[r][c];
        int [][] b = new int[r][c];
        int [][] l = new int[r][c];
        System.out.println("enter values for  matrix 1:");
        for( int i = 0; i <r; i++){
            for( int j = 0; j <c; j++){
                a[i][j] = sc.nextInt();
            }
        }
        System.out.println("enter values for  matrix 2:");
        for( int i = 0; i <r; i++){
            for( int j = 0; j <c; j++){
                b[i][j] = sc.nextInt();
            }
        }
        System.out.println("sub matrix :");
        for( int i = 0; i <r; i++){
            for( int j = 0; j <c; j++){
                l[i][j] = a[i][j] - b[i][j];
            }
        }
        for( int i = 0; i <r; i++){
            for( int j = 0; j <c; j++){
                IO.print(l[i][j] + " ");
            }
            IO.println();
        }

        sc.close();
        

    }
    

}
