import java.util.Scanner;
public class practice7 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a num1:");
        int num1=sc.nextInt();

        System.out.print("Enter a num2:");
        int num2=sc.nextInt();

        System.out.print("Enter a num3:");
        int num3=sc.nextInt();
        
        int max;
        if (num1>num2){
            max=num1;
            if (num1>num3){
                max=num1;
            }
            else{
                max=num3;
            }
        }
        if (num2>num3){
            max=num2;
        }
        else{
            max=num3;
        }
        System.out.println("The maximum number is:"+max);
   } 
}
