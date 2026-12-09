public class RowWithMax1s {
    public static void main(String[] args) {
        System.out.println();

        int arr[][] = { { 0, 0, 0, 1 }, { 0, 0, 1, 1 }, { 0, 1, 1, 1 }, { 1, 1, 1, 1 } };
        int ans = maxOnes(arr);

        System.out.println("Row with max number of ones is: " + ans);

        System.out.println();
        System.out.println();
    }

    static int maxOnes(int arr[][]){
        int ans = -1;
        
        int totalRow = arr.length;
        int totalCol = arr[0].length;

        int max = -1;

        for(int i=0 ; i<totalRow ; i++){

            //Count number of 1s using binary search.
            int s = 0;
            int e = totalCol - 1;
            int numberOf1 = 0;

            int x = -1;
            while(s<=e){
                int mid = (e-s)/2 + s; 
                if(arr[i][mid] == 0){
                    x = mid;
                    s = mid + 1;
                } else{
                    e = mid - 1;
                }
            }
            numberOf1 = totalCol - x - 1;
            if(numberOf1 > max){
                
            }
        }

        return ans;
    }
}
