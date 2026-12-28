import java.util.Scanner;
public class exception_handling9 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter password: ");
        String pass = sc.next();
        sc.close();
        if (pass.length()<8){
            throw new IllegalArgumentException("Password must contian at least 8 characters");
        }
        else{
            System.out.println("Password Accepted");
        }
        
    }
}
