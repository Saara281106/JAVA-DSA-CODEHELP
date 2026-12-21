public class PrintElementsOfArray {
    public static void main(String[] args) {
        System.out.println();

        int arr[] = { 10, 202, 605, 863, 67, 4 };
        printArray(arr , 0);
        System.out.println();
        printArrayReverse(arr , 0);

        System.out.println();
        System.out.println();
    }
 
    static void printArray(int arr[] , int n){
        if(n == arr.length){
            return;
        }

        System.out.print(arr[n] + " ");
        printArray(arr , n+1);
    }

    static void printArrayReverse(int arr[] , int n){
        if(n == arr.length){
            return;
        }

        printArray(arr , n+1);
        System.out.print(arr[n] + " ");
    }


}
