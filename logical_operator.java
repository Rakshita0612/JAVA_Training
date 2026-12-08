public class logical_operator {
    public static void main(String[] args){
        int attendence=80;
        boolean feepaid=true;
        System.out.println(attendence>=75&&feepaid);

        boolean hasId = false;
        boolean haspass=true;
        System.out.println(hasId||haspass);

        boolean isspace=false;
        System.out.println(!isspace);
    }
}
