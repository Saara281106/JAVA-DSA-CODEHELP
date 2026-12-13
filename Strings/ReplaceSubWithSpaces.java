public class ReplaceSubWithSpaces {
    public static void main(String[] args){
        System.out.println();

        String str = "LIELIEILIEAMLIECOOL";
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

        return ans.toString();
    }
}
