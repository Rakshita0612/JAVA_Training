public class GCD {
    public static void main(String[] args) {

        int a = 12;
        int b = 18;
        int gcd = 1;

        int min;

        if (a < b) {
            min = a;
        } else {
            min = b;
        }

        for (int i = 1; i <= min; i++) {
            if (a % i == 0 && b % i == 0) {
                gcd = i;
            }
        }

        System.out.println("GCD = " + gcd);
    }
}