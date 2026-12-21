public class SumAndProduct {
    public static void main(String[] args) {
        System.out.println();

        int arr[] = { 10, 20, 30, 40 };
        System.out.println("Sum: " + sum(arr, 0));
        System.out.println("Product: " + product(arr, 0));

        System.out.println();
        System.out.println();
    }

    static int sum(int arr[], int n) {

        if (n == arr.length) {
            return 0;
        }

        return arr[n] + sum(arr, n + 1);
    }

    static int product(int arr[], int n) {

        if (n == arr.length) {
            return 1;
        }

        return arr[n] * product(arr, n + 1);
    }
}
