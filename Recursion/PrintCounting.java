public class PrintCounting {
    public static void main(String[] args) {
        System.out.println();

        System.out.println("Counting");
        printCount(10);
        System.out.println();
        System.out.println("Reverse Counting");
        printCountReverse(10);

        System.out.println();
        System.out.println();
    }

    static void printCount(int n) {
        if (n == 0) {
            return;
        }
        printCount(n - 1);
        System.out.println(n);
    }

    static void printCountReverse(int n) {
        if (n == 0) {
            return;
        }
        System.out.println(n);
        printCountReverse(n - 1);
    }
}
