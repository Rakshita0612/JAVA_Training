import java.util.Scanner;
public class else_if_ladder {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your mark:");
        int mark=sc.nextInt();
        if (mark>=90&&mark<=100){
            System.out.println("A+");
        }
        else if (mark>=80){
            System.out.println("A");
        }
        else if (mark>=70){
            System.out.println("B");
        }
        else if (mark>=60){
            System.out.println("C");
        }
        else if (mark>=50){
            System.out.println("D");
        }
        else if (mark>=40){
            System.out.println("E");
        }
        else{
            System.out.println("Fail");
        }
    }
}
