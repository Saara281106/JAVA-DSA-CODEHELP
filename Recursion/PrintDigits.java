public class PrintDigits {
    public static void main(String[] args) {
        int n = 137;
        printDigits(n);
    }

    static void printDigits(int n) {

        if (n == 0) {
            return;
        }

        int digit = n % 10;
        n = n / 10;

        printDigits(n);
        System.out.println(digit);
    }
}
