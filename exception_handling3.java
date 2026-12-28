public class exception_handling3 {
    public static void main(String[] args){
        int[] numbers={10,20,30};
        try{

            System.out.println(numbers[5]);
            int result=10/0;
        }
        catch(ArithmeticException e){
            System.out.println("Cannot divide by Zero");
        }
        catch(ArrayIndexOutOfBoundsException e){
            System.out.println("Invaild Array Index");
        }
        System.out.println("Program Completed");
    }
    
}
