public class StringBuilder_methods {
    public static void main(String[] args){
        StringBuilder sb = new StringBuilder(" java programming");
        sb.append(" is fun");
        System.out.println(sb);
        sb.insert(5,"  ");
        System.out.println(sb);
        sb.delete(5,7);
        System.out.println(sb);
        sb.deleteCharAt(0);
        System.out.println(sb);
        sb.replace(5,16,"Python");
        System.out.println(sb);
        int sb1=sb.length();
        System.out.println(sb1);
        char sb2=sb.charAt(2);
        System.out.println(sb2);
        sb.setCharAt(1,'e');
        System.out.println(sb);
        sb.reverse();
        System.out.println(sb);

    }
    
}
