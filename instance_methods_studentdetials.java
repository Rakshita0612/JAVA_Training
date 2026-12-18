public class instance_methods_studentdetials {
    String name;
    int rollno;
    double marks;

    void displayname(){
        System.out.println("Student name "+name);
        System.out.println("Student roll no "+rollno);
        System.out.println("Student marks "+marks);
    }
    public static void main(String[] args){
        instance_methods_studentdetials s1 = new instance_methods_studentdetials();
        s1.name="Anu";
        s1.rollno = 101;
        s1.marks=95;
        s1.displayname();
    }

    
}
