public class PrintNameNTimes {
    public static void main(String[] args) {
        System.out.println();

        int n = 10;
        String name = "Saara";
        printName(n, name);

        System.out.println();
        System.out.println();
    }

    static void printName(int n, String name) {
        if (n == 0) {
            return;
        }

        System.out.println(name);
        printName(n - 1, name);
    }
}
