import java.util.Scanner;

public class Mock1Q3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] broken = new int[n + 1];
        for (int i = 1; i <= n; i++) {
            broken[i] = sc.nextInt();
        }
        System.out.println(countWays(n, broken));
    }

    public static int countWays(int n, int[] broken) {
        long MOD = 1000000007L;
        long[] dp = new long[n + 1];
        dp[0] = 1;
        if (n >= 1) {
            dp[1] = (broken[1] == 1) ? 0 : 1;
            if (n >= 2) {
                dp[2] = (broken[2] == 1) ? 0 : (dp[1] + dp[0]);
            }
        }
        for (int i = 3; i <= n; i++) {
            if (broken[i] == 1) {
                dp[i] = 0;
            } else {
                dp[i] = (dp[i - 1] + dp[i - 2] + dp[i - 3]) % MOD;
            }

        }
        return (int) dp[n];
    }
}