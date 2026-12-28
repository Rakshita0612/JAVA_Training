import java.util.Scanner;
public class exception_handling8 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int balance = 5000;
        System.out.print("Enter Withdrawal amount: ");
        int amount = sc.nextInt();
        sc.close();
        if(amount<=0){
            throw new IllegalArgumentException("Invalid withdrawel amount");
        }
        if(amount>balance){
            throw new IllegalArgumentException("Insufficent balance");
        }
        balance = balance-amount;
        System.out.println("Remaining balance: "+balance);
        
    }
}
