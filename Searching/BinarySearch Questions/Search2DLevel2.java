public class Search2DLevel2 {
    public static void main(String[] args) {
        System.out.println();

        int arr[][] = { { 1, 4, 7, 11, 15 },
                        { 2, 5, 8, 12, 19 },
                        { 3, 6, 9, 16, 22 },
                        { 10, 13, 14, 17, 24 },
                        { 18, 21, 23, 26, 30 } };
        int target = 26;

        int ans[] = search(arr, target);
        for (int i : ans) {
            System.out.print(i + " ");
        }

        System.out.println();
        System.out.println();
    }

    static int[] search(int arr[][], int target) {
        int ans[] = { -1, -1 };

        int totalRow = arr.length;
        int totalCol = arr[0].length;

        int row = 0;
        int col = totalCol - 1;
        while(row<=(totalRow - 1) && col>=0){
            if(arr[row][col] == target){
                int answer[] = {row,col};
                return answer;
            } else if(arr[row][col] < target){
                row++;
            } else{
                col --;
            }
        }

        return ans;
    }
}
