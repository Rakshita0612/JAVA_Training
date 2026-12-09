import java.util.Scanner;
public class practice6 {
 public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    System.out.print("Enter the age:");
    int age = sc.nextInt();

    System.out.print("Enter the citizenship:");
    String citizenship = sc.next();

    if (age>=18){
        if (citizenship.equals("Indian")){
            System.out.println("Eligible to vote");
        }
    }
    else{
        System.out.println("Not Eligible to vote");
    }
    sc.close();
 }   
}
