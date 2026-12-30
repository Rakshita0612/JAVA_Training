import java.util.*;
public class collections_array3 {
    public static void main(String[] args){
        ArrayList<String> shoping = new ArrayList<>();
        shoping.add("ToothBrush");
        shoping.add("Shampoo");
        shoping.add("Soap");
        shoping.add("Moisturizer");
        shoping.add("Sunscreen");
        shoping.add("Panner");
        System.out.println("Shopping list:"+shoping);
        shoping.set(2,"Milk");
        System.out.println(shoping.contains("Sunscreen")); 
        shoping.remove(3);
        System.out.println("Shoping list after updating:"+shoping);  
    }
    

}
