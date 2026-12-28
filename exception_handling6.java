public class exception_handling6 {
    public static void main(String[] args){
        int age=15;
        try{
            if(age<18){
                throw new Exception("Not elegible to vote!");
            }
            System.out.println("Eligible to vote!!");
        }
        catch(Exception e){
            System.out.println(e.getMessage());
        }
    }
    
}
