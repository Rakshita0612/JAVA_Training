import java.util.Scanner;
public class execption_handling10 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter qunatity:");
        int quan = sc.nextInt();
        int price =100;
        sc.close();
        if (quan<=0){
            throw new IllegalArgumentException("Quantity cann't be Zero");
        }
        System.out.println("total price: "+quan*price);
    }
}
