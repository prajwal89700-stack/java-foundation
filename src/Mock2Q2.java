import java.util.Scanner;

public class Mock2Q2 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] nums = new int[n];
        for(int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }
        int h = sc.nextInt();
        System.out.println(mock2Q2(nums, h));
    }
    public static int mock2Q2(int[] boxes, int h) {
        int low = 1;
        int high = 0;

        for( int b : boxes) {
            high = Math.max(high, b);
        }
        int ans = high;
        while(low <= high) {
            int mid = low + (high - low) /2;
            long hours = 0;
            for(int b : boxes) {
                hours += (b + mid -1L) / mid;
            }
            if(hours <= h) {
                ans = mid;
                high = mid - 1;
            }else{
                low = mid + 1;
            }
        }
        return ans;
    }
}
