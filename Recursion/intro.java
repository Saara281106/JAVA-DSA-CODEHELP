public class intro {
    public static void main(String[] args){
        System.out.println();

        printHello(10);

        System.out.println();
        System.out.println();
    }

    static void printHello(int n){
        if(n == 0){
            return;
        }

        System.out.println("Hello Recursion");
        printHello(n-1);
    }
}
