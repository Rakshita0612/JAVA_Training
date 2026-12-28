import java.util.Scanner;
public class exception_handling7 {
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter your age: ");
        int age = sc.nextInt();
        sc.close();
        if(age<18){
            throw new IllegalArgumentException("You're not eligible to vote!!");
        }
        System.out.println("You are eligible to vote!!");
        
    }
}
