public class HouseRobberProblem {
    public static void main(String[] args){
        System.out.println();

        int arr[] = {2,7,9,3,1,78};
        int index = 0;
        System.out.println("Total money: " + houseRob(arr, index));

        System.out.println();
        System.out.println();
    }

    static int houseRob(int arr[], int index){
        //Base Case
        if(index>=arr.length){
            return 0;
        }
        
        int includeAns = arr[index] + houseRob(arr, index+2);
        int excludeAns = 0 + houseRob(arr, index+1);
        return Math.max(includeAns, excludeAns);
    }
}
