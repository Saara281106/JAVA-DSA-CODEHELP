public class MostFrequentChar {
    public static void main(String[] args){
        System.out.println();

        String s = "output";
        char ans = frequentChar(s);
        System.out.println("Most frequent character: " + ans);

        System.out.println();
        System.out.println();
    }

    static char frequentChar(String s){

        //Array of size 26 to store frequency of each character
        int[] freq = new int[26];

        //Traverse the string and update freq of each char in array.
        for(int i=0 ; i<s.length() ; i++){
            char currChar = s.charAt(i);
            freq[currChar - 'a']++;
        }

        //Traverse the array and return the first element with max frequency
        int maxFreq = -1;
        char ans = 'a';
        int index = -1;
        for(int i=0 ; i<26 ; i++){
            if(freq[i] > maxFreq){
                maxFreq = freq[i];
                // ans =(char)(i + 'a');
                index = i;
            }
        }
        ans = (char)(index + 'a');
        return ans ;
    }
}
