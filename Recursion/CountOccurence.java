public class CountOccurence {
    public static void main(String[] args) {
        int arr[] = { 10, 20, 30, 40, 20, 30, 50, 60, 70, 20, 40 };
        System.out.println(countElement(arr, 0, 30, 0));
    }

    static int countElement(int arr[], int i, int target, int count) {
        if (i == arr.length) {
            return count;
        }
        if (target == arr[i]) {
            count++;
        }
        int ans = countElement(arr, i + 1, target, count);
        return ans;
    }
}
