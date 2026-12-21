public class StringCompression {
    public static void main(String[] args) {
        System.out.println();

        char[] ch = { 'a', 'a', 'b', 'b', 'b', 'c', 'c', 'c', 'c', 'c', 'c', 'c', 'c' };
        int length = lenOfCompStr(ch);
        System.out.println("Length of compressed string: " + length);

        System.out.println();
        System.out.println();
    }

    static int lenOfCompStr(char[] ch) {

        int readIndex = 0;
        int writeIndex = 0;

        while(readIndex < ch.length ){
            char currChar = ch[readIndex];
            int count = 0;

            while(readIndex < ch.length && currChar == ch[readIndex] ){
                count ++;
                readIndex ++;
            }

            ch[writeIndex] = currChar;
            writeIndex ++;
            
            if(count > 1){
                String countStr = String.valueOf(count);
                for(char digit: countStr.toCharArray()){
                    ch[writeIndex] = digit;
                    writeIndex ++;
                }
            }

        }
        return writeIndex;
    }
}
