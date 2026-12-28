import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class GenerateSubsequence {
    public static void main(String[] str) {
        System.out.println();

        String s = "abc";
        List<String> ans = new ArrayList<>();
        StringBuilder output = new StringBuilder();
        int index = 0;

        getSubsequence(s, output, index, ans);
        Collections.sort(ans);
        System.out.println(ans);

        System.out.println();
        System.out.println();
    }

    static void getSubsequence(String s, StringBuilder output, int index, List<String> ans) {

        // Bace Case
        if (index >= s.length()) {
            String subsequence = output.toString();
            ans.add(subsequence);
            return;
        }

        // Ek case hum solve krenge.

        // Include call
        char ch = s.charAt(index);
        output.append(ch);
        getSubsequence(s, output, index + 1, ans);

        // Exclude Call
        output.deleteCharAt(output.length() - 1);
        getSubsequence(s, output, index + 1, ans);

    }

}
