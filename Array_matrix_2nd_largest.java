import java.util.Scanner;
public class Array_matrix_2nd_largest {
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter number of rows:");
        int rows = sc.nextInt();

        System.out.print("Enter number of rows:");
        int cols = sc.nextInt();

        int[][] arr = new int[rows][cols];

        System.out.println("Enter valuse for array:");
        for(int i=0;i<rows;i++){
            for(int j=0;j<cols;j++){
                arr[i][j] = sc.nextInt();
            }
        }

        int max=arr[0][0];
        for(int i=0;i<rows;i++){
            for(int j=0;j<cols;j++){
                
            }
        }
    }
}
