public class FibonacciNumber {
    public static void main(String[] args) {
        System.out.println();

        int n = 10;

        //If we want to print number
        System.out.println(fibonacciNumber(n));

        //If we want to print series
        for(int i=0 ; i<=n ; i++){
            System.out.print(fibonacciNumber(i) + " ");
        }

        System.out.println();
        System.out.println();
    }

    static int fibonacciNumber(int n) {
        if (n == 0)
            return 0;

        if (n == 1)
            return 1;

        return fibonacciNumber(n - 1) + fibonacciNumber(n - 2);
    }
}
