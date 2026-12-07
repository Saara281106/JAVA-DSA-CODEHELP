public class SingleNonDuplicate {
    public static void main(String[] args) {
        System.out.println();

        int arr[] = { 1, 1, 2, 2, 3, 4, 4, 5, 5, 6, 6, 7, 7, 8, 8 };
        // We have to find single element in the array as we can see its 50 but how will
        // computer know this ?
        int ans = singleNonDuplicate(arr);
        System.out.println("The single non repeated element is: " + ans);

        System.out.println();
        System.out.println();
    }

    static int singleNonDuplicate(int[] arr) {

        int s = 0;
        int e = arr.length - 1;
        if (s == e) {
            return arr[s];
        }
        // To handle edge cases
        if (arr[0] != arr[1]) {
            return arr[0];
        }
        if (arr[(arr.length - 1)] != arr[(arr.length - 2)]) {
            return arr[(arr.length) - 1];
        }

        while (s <= e) {
            int mid = (e - s) / 2 + s;
            if (arr[mid] != arr[mid - 1] && arr[mid] != arr[mid + 1]) {
                return arr[mid];
            }
            if ((arr[mid] == arr[mid - 1] && mid % 2 != 0) || (arr[mid] == arr[mid + 1] && mid % 2 == 0)) {
                s = mid + 1;
            } else if ((arr[mid] == arr[mid - 1] && mid % 2 == 0) || (arr[mid] == arr[mid + 1] && mid % 2 != 0)) {
                e = mid - 1;
            }
        }
        return -1;
    }
}
