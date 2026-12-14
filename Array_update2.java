public class Array_update2 {
    public static void main(String[] args) {

        int arr[] = {10, 20, 30, 40, 50};

        arr[2] = 100;

        System.out.println("Updated Array:");

        for(int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}