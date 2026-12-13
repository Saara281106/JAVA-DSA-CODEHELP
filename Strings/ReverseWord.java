public class ReverseWord {
    public static void main(String[] args) {
        System.out.println();

        String s = "  sky is   blue and white   ";
        String ans = reverse(s);
        System.out.println(ans);

        System.out.println();
        System.out.println();
    }

    static String reverse(String s) {
        StringBuilder answer = new StringBuilder();
        int i = s.length() - 1;
        while (i >= 0) {
            while (i >= 0 && s.charAt(i) == ' ') {
                i--;
            }
            if (i < 0) {
                break;
            }

            int j = i;
            while (j >= 0 && s.charAt(j) != ' ') {
                j--;
            }
            answer.append(s.substring(j + 1, i + 1));
            while (j >= 0 && s.charAt(j) == ' ') {
                j--;
            }

            if (j >= 0) {
                answer.append(" ");
            }
            i = j;
        }
        return answer.toString();
    }
}
