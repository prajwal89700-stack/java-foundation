import java.util.Scanner;

public class Mock2Q3 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] gold = new int[n];
        for(int i = 0; i < n; i++) {
            gold[i] = sc.nextInt();
        }
        System.out.println(maxGold(gold));
    }
    public static long maxGold(int[] gold){
        int n = gold.length;
        if(n == 1) {
            return gold[0];
        }
        long[] dp = new long[n];
        dp[0]= gold[0];
        dp[1] = Math.max(gold[0], gold[1]);
        for(int i = 2; i <= n; i++) {
            dp[i] = Math.max(dp[i - 1], dp[i - 2] + gold[i]);
        }
        return dp[n - 1];
    }
}
