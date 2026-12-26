public class FindMinElement {
    public static void main(String[] args) {
        System.out.println();

        int arr[] = { 10, 20, 42, 15, 60, 21, -78 };
        int mini = Integer.MAX_VALUE;
        maxElement(arr, 0, mini);

        System.out.println();
        System.out.println();
    }

    static void maxElement(int arr[], int i, int mini) {
        if (i >= arr.length) {
            System.out.println("Max Element is: " + mini);
            return;
        }

        if (arr[i] < mini) {
            mini = arr[i];
        }

        maxElement(arr, i + 1, mini);
    }

}
