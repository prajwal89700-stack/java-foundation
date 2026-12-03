import java.util.*;

public class ColdDrill3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] w = new int[n];
        for(int i = 0; i < n; i++) {
            w[i] = sc.nextInt();
        }
        int l = sc.nextInt();
        System.out.println(minBoats(w, l));
    }
    public static int minBoats(int[] w, int limit) {
        Arrays.sort(w);
        int l = 0;
        int r = w.length - 1;
        int boats = 0;
        while(l <= r) {
            if(w[l] + w[r] <= limit) {
                l++;
            }
                r--;
                boats++;

        }
        return boats;
    }
}
