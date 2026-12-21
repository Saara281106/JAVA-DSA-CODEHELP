public class PowerOfTwo {
    public static void main(String[] args) {
        System.out.println(powerOfTwo(5));
    }

    static int powerOfTwo(int n) {
        if (n == 0) {
            return 1;
        }

        return 2 * powerOfTwo(n - 1);
    }
}
