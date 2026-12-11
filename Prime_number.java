package Java_training2;

import java.util.Scanner;
public class Prime_number {
    public static void mian(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number:");
        int num=sc.nextInt();
        boolean flag=true;
        if (num<=1){
            flag=false;
        }
        else{
            for (int i=2;i<num;i++){
                if (num%i==0){
                    flag=false;
                    break;
                }

            }
            if (flag){
                System.out.println("It is a Prime Number");
            }
            else{
                System.out.println("It is Not a Prime Number");
            }

        }
        sc.close();
    }
}
