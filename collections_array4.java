import java.util.*;
public class collections_array4 {
    public static void main (String[] args){
        ArrayList<Integer> Salary = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        int num = 5;
        System.out.println("Enter 5 Slaries:");
        for(int i = 0;i<num;i++){
            Salary.add(sc.nextInt());
        }
        System.out.println("Salaries:"+Salary);
        System.out.println(Salary.size());
        System.out.println(Salary.contains(2500));
        Salary.set(2,50000);
        System.out.println("Upadated Salary:"+Salary);
    }  
}
