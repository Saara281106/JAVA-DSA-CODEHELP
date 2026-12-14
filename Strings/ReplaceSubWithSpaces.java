public class ReplaceSubWithSpaces {
    public static void main(String[] args){
        System.out.println();

        String str = "LIELIEILIEAMLIECOOLLIESaaraLIExyz";
        String sub = "LIE";

        System.out.println("The code word is: " + secretMessage(str, sub));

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
            if((str.charAt(i) == sub.charAt(0)) && (i+m<=n) && (str.substring(i,i+m).equals(sub)) ){
                ans.append(' ');
                i += m;
            } else{
                ans.append(str.charAt(i));
                i++;
            }
        }

        return ans.toString().trim();
    }
}
