import java.util.HashMap;
import java.util.Scanner;

public class Mock2Q1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] nums = new int[n];
        for(int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }
        System.out.println(mock2Q1(nums));
    }
    public static int mock2Q1(int[] nums){

        HashMap<Integer, Integer> map = new HashMap<>();

        for( int x : nums){
            map.put(x, map.getOrDefault(x, 0) + 1);
        }
        for(int x : nums) {
            if(map.get(x) == 1){
                return x;
            }
        }

        return -1;
    }
}
