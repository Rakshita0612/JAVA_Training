public class String_StringBuilder{
    public static void main(String[] args){
        StringBuilder  sb = new StringBuilder("Hello");
        sb.append("world");
        System.out.println(sb);
        sb.insert(2,"xx");
        System.out.println(sb);
    }
}