public class Factorial {
    public static void main(String[] args) {
        System.out.println();

        int ans = factorial(5);
        System.out.print(ans);

        System.out.println();
        System.out.println();
    }

    static int factorial(int n) {
        if (n == 0) {
            return 1;
        }
        return n * factorial(n - 1);
    }
}
