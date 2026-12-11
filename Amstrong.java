import java.util.Scanner;
public class Amstrong {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number:");
        int n = sc.nextInt();
        int original = n;
        int temp=n;
        int count=0;
        int digit = 0;
        int sum = 0;
        if (n<0){
            System.out.println("Not an Amstrong Number");
        }else{
            do{
                count++;
                temp = temp/10;
                }while(temp!=0);
                temp = n;
            while(temp!=0){
                digit = temp%10;
                sum = sum+(int) Math.pow(digit,count);
                temp = temp/10;
            }
            if (sum == original){
                System.out.println(original+" is an Amstrong number");
            }
            else{
                System.out.println(original+" is not an Amstrong Number");
            }
        }sc.close();
    }
}
