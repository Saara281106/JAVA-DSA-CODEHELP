public class ReplaceSubWithSpaces {
    public static void main(String[] args){
        System.out.println();

        String str = "LIELIEILIEAMLIECOOLLIESaaraLIELIELIExyz";
        String sub = "LIE";

        System.out.println("The code word is: " + codeWord(str, sub));

        System.out.println();
        System.out.println();
    }

    static String codeWord(String str , String sub){
        
        //Using java methods.
        str = str.replace(sub , " ");
        str = str.trim();

        return str;
    }

    static String secretMessage(String str , String sub){
        StringBuilder ans = new StringBuilder();
        int n = str.length();
        int m = sub.length();

        int i=0;
        while(i<n){
            if(str.substring(i,i+m) == sub && i+m<=n){
                ans.append(' ');
                i = m;
            } else{
                ans.append(str.charAt(i));
                i++;
            }
        }

        return ans.toString().trim();
    }
}
