import java.util.Scanner;
public class practice9 {
    public static void main(String[] args) {
       Scanner sc=new Scanner(System.in);
       System.out.print("Enter amount:");
       double amount=sc.nextDouble();

       System.out.print("Enter membership type:");
       String membershipType=sc.next();
       double discount=0;
       if (amount>=500) {
            if 
            (membershipType.equals("Premium")){
                discount=discount+(amount*0.2);
                amount=amount-(amount*0.2);
            }
            else{
                discount=discount+(amount*0.1);
                amount=amount-(amount*0.1);
            }
        }
        if (amount<5000){
            if (amount>=2000){
                    discount=discount+(amount*0.05);
                    amount=amount-(amount*0.05);
            }
        }
        System.out.println("Discount: " + discount);
        System.out.println("Final Amount: " + amount);
        sc.close();
    }
}
