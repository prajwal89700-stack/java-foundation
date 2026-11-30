import java.util.Scanner;

public class Mock1Q1 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] nums = new int[n];

        for(int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }
        mock1(nums);
    }
    public static void mock1(int[] nums){
        long positiveSum = 0;
        int increaseDays = 0;
        for(int i = 0; i < nums.length; i++) {
            if (nums[i] > 0) {
                positiveSum += nums[i];
            }
        }
                for (int i = 1; i < nums.length; i++) {
                    if (nums[i] > nums[i - 1]) {
                        increaseDays++;
                    }
                }
        System.out.println(positiveSum + " " + increaseDays);
    }
}
