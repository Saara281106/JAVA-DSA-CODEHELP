public class SearchingIn2DArray {
    public static void main(String[] args) {
        System.out.println();

        int arr[][] = { { 1, 3, 5, 7 }, { 10, 11, 16, 20 }, { 23, 30, 34, 60 } };
        int target = 60;

        int ans[] = search(arr, target);
        for(int i: ans){
            System.out.print(i + " ");
        }

        System.out.println();
        System.out.println();
    }

    static int[] search(int arr[][] , int target){
        int ans[] =  {-1,-1};
        
        int s = 0;
        int e = (arr.length * arr[0].length)-1;

        while(s<=e){
            int mid = (e-s)/2 + s ;

            int rowIndex = mid/arr[0].length ;
            int colIndex = mid%arr[0].length;

            if(target == arr[rowIndex][colIndex]){
                int answer[] = {rowIndex , colIndex};
                return answer;
            }
            else if(target < arr[rowIndex][colIndex]){
                e = mid - 1;
            }  else{
                s = mid + 1;
            }
        }

        return ans;
    }
}
