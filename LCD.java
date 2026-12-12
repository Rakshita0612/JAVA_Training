public class LCD{
    public static void main(String[] args){
        int d1=3;
        int d2=7;
        int lcd;
        if (d1>d2){
            lcd=d1;
        }
        else{
            lcd=d2;
        }
        while(lcd%d1!=0||lcd%d2!=0){
            lcd++;
        }
        System.out.println("the LCD of "+d1+" and "+d2+" is: "+lcd);
    }

    
}
