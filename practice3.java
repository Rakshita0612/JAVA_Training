import java.util.Scanner;
public class practice3 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a number:");
        int num=sc.nextInt();
        if (num>0){
            System.out.println("Postive");
        }
        else{
            System.out.println("Negative");
        }
        sc.close();
    }
}
