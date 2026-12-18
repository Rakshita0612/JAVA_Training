import java.util.Scanner;
public class Array_matrix_max_number {
    public static void main(String[] arg){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of rows:");
        int rows = sc.nextInt();

        System.out.print("Enter number of coloumns:");
        int columns = sc.nextInt();

        int[][] arr = new int[rows][columns];
        
        System.out.println("Enter the elments of array:");
        for(int i=0;i<rows;i++){
            for(int j=0;j<columns;j++){
               arr[i][j] = sc.nextInt(); 
            }
        }
        int max=arr[0][0];


        for(int i=0;i<rows;i++){
            for(int j=0;j<columns;j++){
                if (max<arr[i][j]){
                    max=arr[i][j];
                }
            }
        }
        System.out.println("The maximum element in 2d array is"+max);
        sc.close();
    }
}
