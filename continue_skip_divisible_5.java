public class continue_skip_divisible_5 {
    public void main(String[] args){
        for (int i=1;i<=30;i++){
            if (i%5==0){
                continue;
            }
            System.out.println(i);
        }
    }
    
}
