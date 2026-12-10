import java.util.Scanner;
public class do_while_menu {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int choice;
        do{
            System.out.println("--MENU--");
            System.out.println("1.HOME");
            System.out.println("2.PROFILE");
            System.out.println("3.SETTINGS");
            System.out.println("4.Exit");
            choice = sc.nextInt();
        }while(choice!=0);
        System.out.println("Exited");
        sc.close();
    }
    
}
