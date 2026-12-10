public class do_while_sum {
    public static void main(String[] args){
        int i=1;
        int sum=0;
        do{
            sum += i;
            i++;
        }while(i<=10);
        System.out.println("Sum of numbers from 1 to 10 is: " + sum);
    }
}
