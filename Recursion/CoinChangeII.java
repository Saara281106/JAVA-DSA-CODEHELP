public class CoinChangeII {
    public static void main(String[] args) {
        System.out.println();

        int arr[] = { 1, 2, 5 };
        int amount = 5;
        int index = 0;

        System.out.println("Number of ways to make the amount: " + ways(arr, amount, index));

        System.out.println();
        System.out.println();
    }

    static int ways(int arr[], int amount, int index) {
        // Base Case
        // agr amount 0 ban gya base case reached and 1 way mil gya
        if (amount == 0) {
            return 1;
        }
        //agr amount -ve gyi toh mltb no way exist
        if(amount < 0){
            return 0;
        }
        //agr pura array traverse ho gya but ek bhi solution ni mila toh mltb 0 ways.
        if(index >= arr.length){
            return 0;
        }

        // agr hume 50 amoumt banani hai aur current coin 5 ka hai toh remaining amount
        // 45 reh jayegi agr humne 5 ka coin include kia
        int includeAns = ways(arr, amount - arr[index], index);

        // humne 5 ka coin exclude kr dia toh 50 amount mein koi change ni ayega
        // 5 exclude krne ka mtlb its time to move on to next coin
        int excludeAns = ways(arr, amount, index + 1);

        return includeAns + excludeAns;
    }
}
