import java.io.*;
public class exception_handling{
    public static void main(String[] args){
        try{
            FileReader file = new FileReader("text.txt");
            System.out.println("File opened");
        }
        catch(IOException e){
            System.out.println("File not Found");
        }
    }
}