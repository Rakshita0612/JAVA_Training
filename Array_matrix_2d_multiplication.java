import java.util.Scanner;
public class Array_matrix_2d_multiplication {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter rows of first matrix: ");
        int r1 = sc.nextInt();

        System.out.print("Enter columns of first matrix: ");
        int c1 = sc.nextInt();

        System.out.print("Enter rows of second matrix: ");
        int r2 = sc.nextInt();

        System.out.print("Enter columns of second matrix: ");
        int c2 = sc.nextInt();

        int[][] A=new int[r1][c1];
        int[][] B=new int[r2][c2];
        int[][] result= new int[r1][c2];

        if (c1!=r2){
            System.out.println("Invalid Input");
        }
        else{
            System.out.println("Enter values for Matrix A:");
            for(int i=0;i<r1;i++){
                for(int j=0;j<c1;j++){
                    A[i][j]=sc.nextInt();
                }
            }
            System.out.println("Enter valus for Matrix B:");
            for(int i=0;i<r2;i++){
                for(int j=0;j<c2;j++){
                    B[i][j]=sc.nextInt();
                }
            }
            for(int i=0;i<r1;i++){
                for(int j=0;j<c2;j++){
                    result[i][j]=0;
                    for(int k=0;k<c1;k++){
                        result[i][j]+=A[i][k]*B[k][j];
                    }

                }
            }
            System.out.println("Multiplication Result:");
            for(int i=0;i<r2;i++){
                for(int j=0;j<c2;j++){
                    System.out.print(result[i][j]+" ");
                }
                System.out.println();
            }
        }
        
        sc.close();
    }    
}
