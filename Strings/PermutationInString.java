public class PermutationInString {
    public static void main(String[] args) {
        System.out.println();

        String s1 = "ab";
        String s2 = "eidbaooo";
        boolean isPermutation = permutationOfStrUsingSW(s1, s2);

        System.out.println(isPermutation);

        System.out.println();
        System.out.println();
    }

    static boolean permutationOfStr(String s1, String s2) {

        int n = s1.length();
        int m = s2.length();

        if (n > m) {
            return false;
        }

        // frequency array for s1.
        int[] freqS1 = new int[26];
        for (int i = 0; i < n; i++) {
            char currChar = s1.charAt(i);
            freqS1[currChar - 'a']++;
        }

        for (int i = 0; i < (m - (n - 1)); i++) {

            // Create Window
            String window = s2.substring(i, i + n);
            // Create frequency table for each window
            int[] freqWindow = new int[26];
            for (int j = 0; j < window.length(); j++) {
                char currChar = window.charAt(j);
                freqWindow[currChar - 'a']++;
            }
            // Compare freq
            if (compareFreq(freqS1, freqWindow)) {
                return true;
            }
        }
        return false;
    }

    static boolean permutationOfStrUsingSW(String s1, String s2) {

        // We have to reduce the time complexity in order to get an optimized solution.
        int n = s1.length();
        int m = s2.length();

        if (n > m) {
            return false;
        }

        // frequency array for s1.
        int[] freqS1 = new int[26];
        for (int i = 0; i < n; i++) {
            char currChar = s1.charAt(i);
            freqS1[currChar - 'a']++;
        }

        // Window length will be n
        int windowLength = n;
        int i = 0;

        // declare an array for frequency window.
        int freqWindow[] = new int[26];

        // starting with first window
        for (i = 0; i < windowLength; i++) {
            char currChar = s2.charAt(i);
            freqWindow[currChar - 'a']++;
        }

        if (compareFreq(freqS1, freqWindow)) {
            return true;
        } else {
            // agar first window ke lie true nahi aya toh continue the loop
            // Humara i ab next new element pe hoga
            // ab hume new element add krna hai aur purana element remove krna hai window se
            // that means hume bss freq table li value delete and add krni hai
            while (i < m) {

                // ab uss new char ki freuquency update krdo
                char currChar = s2.charAt(i);
                freqWindow[currChar - 'a']++;

                // old char ki freuqncy minus krdo.
                int oldCharIndex = i - windowLength;
                char oldChar = s2.charAt(oldCharIndex);
                freqWindow[oldChar - 'a']--;

                // ab compare krlo new frequencies ko
                if (compareFreq(freqS1, freqWindow)) {
                    return true;
                }

                i++;
            }
        }

        return false;
    }

    static boolean compareFreq(int arr1[], int arr2[]) {

        for (int i = 0; i < 26; i++) {
            if (arr1[i] != arr2[i]) {
                return false;
            }
        }
        return true;
    }
}
