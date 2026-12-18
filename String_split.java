public class String_split {
    public static void main(String[] args){
        String str ="Hello world";
        String[] arr= str.split("o");
        for(int i=0;i<arr.length;i++){
            System.out.println(arr[i]+" ");
        }

    }
    
}
