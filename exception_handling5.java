import java.util.Scanner;
public class exception_handling5 {
    public static void main(String[] args){
        try{
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter employee id: ");
            int empId = sc.nextInt();
            System.out.print("Enter salary: ");
            int salary = sc.nextInt();
            int bounus=2; 
            sc.close();
            try{
                if(salary<=0){
                    throw new Exception("Salary can't be zero");
                }

                System.out.println( bounus*salary);
            }
            catch(Exception e){
                System.out.println(e.getMessage());
            }
            

        }
        catch(Exception e){
            System.out.println("Inavalid input");
        }
        System.out.println("Program completed!!");
        
        
    }
    
}
