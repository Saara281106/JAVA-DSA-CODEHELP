public class FindMaxElement {
    public static void main(String[] args) {
        System.out.println();

        int arr[] = { 10, 20, 42, 15, 60, 21 };
        int maxi = Integer.MIN_VALUE;
        maxElement(arr , 0 ,maxi);

        System.out.println();
        System.out.println();
    }

    static void maxElement(int arr[] , int i, int maxi){
        if(i >= arr.length){
            System.out.println("Max Element is: " + maxi);
            return;
        }

        if(arr[i] > maxi){
            maxi = arr[i];
        }

        maxElement(arr, i+1, maxi);
    }

}
