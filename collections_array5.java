import java.util.*;
public class collections_array5 {
    public static void main(String[] args){
        LinkedList<String> movies = new LinkedList<>();
        movies.add("OH");
        movies.add("Doomsday");
        movies.add("Mara");
        movies.add("Pizza");
        movies.add("HI");
        System.out.println(movies);
        movies.addFirst("Amaran");
        movies.addLast("KGF");
        System.out.println(movies.peek());
        System.out.println(movies.poll());
        movies.remove("Doomsday");
        System.out.println(movies.contains("HI"));
        System.out.println(movies.size());
        System.out.println(movies);
    }
}
