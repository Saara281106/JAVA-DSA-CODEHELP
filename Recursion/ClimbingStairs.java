import java.util.Scanner;

public class ClimbingStairs {
    public static void main(String[] args) {
        System.out.println();

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of steps: ");
        int n = sc.nextInt();
        System.out.println("Ways to climb " + n + " steps are: " + climbingStairs(n));
        sc.close();

        System.out.println();
        System.out.println();
    }

    static int climbingStairs(int n) {
        if (n == 1) {
            return 1;
        }
        if (n == 2) {
            return 2;
        }
        return climbingStairs(n - 1) + climbingStairs(n - 2);
    }
}
