public class SearchInUnboundedArray {
    public static void main(String[] args) {
        System.out.println();

        // We cannot make an unbounded (infinite) array here so lets take a long array
        int arr[] = { 10, 20, 30, 40, 50, 60, 70, 80, 90, 100, 110, 120, 130, 140, 150, 160, 170, 180, 190, 200, 210,
                220 };
        int target = 90;
        int ans = unboundedSearch(arr, target);

        System.out.println("The index of target element is : " + ans);

        System.out.println();
        System.out.println();
    }

    static int unboundedSearch(int arr[], int target) {
        int ans = -1;

        if (arr[0] == target) {
            return 0;
        }

        int start = -1;
        int end = -1;
        int i = 1;
        while (arr[i] <= target) {
            i = i * 2;
        }
        if (arr[i] > target) {
            start = i / 2;
            end = i;
        } else{
            return -1;
        }

        while (start <= end) {
            int mid = (end - start) / 2 + start;
            if (arr[mid] == target) {
                return mid;
            } else if (arr[mid] < target) {
                start = mid + 1;
            } else {
                end = mid - 1;
            }
        }

        return ans;
    }
}
