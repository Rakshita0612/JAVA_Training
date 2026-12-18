import java.util.Scanner;
public class sumofdigits {
    static int sod(int n ){
        if(n==0){
            return 0;
        }else{
            return (n%10)+sod(n/10);
        }
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number:");
        int num=sc.nextInt();
        System.out.println("Sum of "+ num+ " is " + sod(num));
sc.close();
    }
}
