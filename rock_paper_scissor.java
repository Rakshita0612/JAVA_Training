import java.util.Random;
import java.util.Scanner;
public class rock_paper_scissor {
    static int computer_choice(){
        Random r = new Random();
        return r.nextInt(3);
    }
    static String getchoice(int choice){
        if(choice==0){
            return "rock";
        }
        else if(choice==1){
            return "paper";
        }
        else{
            return "scissor";
        }
    }
    static void findwinner(int user,int computer){
        if (user==computer){
            System.out.println("Match draw");
        }
        else if((user==2&&computer==1)||(user==0&&computer==2)||(user==1&&computer==0)){
            System.out.println("you win!");
        }
        else{
            System.out.println("computer wins!");
        }
    }
    public static void main(String[] args){
        Scanner sc = new Scanner (System.in);
        System.out.println("0-rock");
        System.out.println("1-paper");
        System.out.println("2-scissor");
        System.out.println("Enter your choice:");
        int user = sc.nextInt();
        if(user<0||user>2){
            System.out.println("Invalid input");
        }
        else{
            
           int computer= rock_paper_scissor.computer_choice();
           String ch = rock_paper_scissor.getchoice(computer);
           System.out.println("Computer's choice: "+ ch);
           rock_paper_scissor.findwinner(user, computer);
        }sc.close();
    }

}
