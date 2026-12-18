public class Array_matrix_transpopse {
    public static void main(String[] args){
        int[][] matrix={
            {10,20,30},
            {40,50,60}
        };
        int rows = matrix.length;
        int cols = matrix[0].length;
        int[][] transpose = new int[cols][rows];
    
        for(int i =0;i<rows;i++){
            for(int j=0;j<cols;j++){
                transpose[j][i]=matrix[i][j];
            }
        }
        System.out.println("Transpose matrix:");
        for(int i=0;i<cols;i++){
            for(int j=0;j<rows;j++){
                System.out.print(transpose[i][j]+" ");
            }
            System.out.println();
        }
    }
}
