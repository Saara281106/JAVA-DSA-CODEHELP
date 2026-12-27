public class BinarySearch {
    public static void main(String[] args) {
        System.out.println();

        int arr[] = { 10, 20, 30, 40, 50, 60, 70, 80, 90, 100 };
        int target = 100;

        System.out.println("Target is at: " + binarySearch(arr, target, 0, arr.length - 1));

        System.out.println();
        System.out.println();
    }

    static int binarySearch(int arr[], int target, int start, int end) {
        if (start > end) {
            return -1;
        }

        int mid = (end - start) / 2 + start;
        if (target == arr[mid]) {
            return mid;
        } else if (target < arr[mid]) {
            return binarySearch(arr, target, start, mid - 1);
        } else {
            return binarySearch(arr, target, mid + 1, end);
        }

    }
}
