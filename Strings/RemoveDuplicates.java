public class RemoveDuplicates {
    public static void main(String[] args) {
        System.out.println();

        String s = "abbaca";
        String ans = removeDuplicates(s);

        System.out.println("String after removing duplicates: " + ans);

        System.out.println();
        System.out.println();
    }

    static String removeDuplicates(String s) {
        StringBuilder ans = new StringBuilder();

        if(s.length() == 0){
            return "";
        }
        ans.append(s.charAt(0));
        
        for (int i = 1; i < s.length(); i++) {

            // Current character nikal lo.
            char currChar = s.charAt(i);
            if (ans.length() == 0) {
                ans.append(currChar);
            } else {
                char lastIndexChar = ans.charAt(ans.length() - 1);
                if (currChar == lastIndexChar) {
                    ans.deleteCharAt(ans.length() - 1);
                } else {
                    ans.append(currChar);
                }
            }

        }
        return ans.toString();
    }
}
