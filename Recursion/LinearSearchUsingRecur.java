public class LinearSearchUsingRecur {
    public static void main(String[] args) {
        System.out.println();

        int arr[] = {10 , 78 , 98 , 76 , 42 , 100};
        int target = 42;
        linearSearch(arr , target , 0);

        System.out.println();
        System.out.println();
    }

    static void linearSearch(int arr[] , int target , int i){
        if(arr.length == i){
            return;
        }

        if(arr[i] == target){
            System.out.println("Element is at: " + i); 
        }

        linearSearch(arr , target , i+1);
    }

}
