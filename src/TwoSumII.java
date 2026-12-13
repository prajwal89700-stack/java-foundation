import java.util.*;
class TwoSumII {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int[] m = new int[n];
        for(int i = 0; i < n; i++) {
            m[i] = sc.nextInt();
        }
        int target = sc.nextInt();
        System.out.println(Arrays.toString(twoSum(m,target)));
    }
    public static int[] twoSum(int[] nums, int target) {
        int left = 0;
        int right = nums.length - 1;
        while(left < right) {
            int sum = nums[left] + nums[right];
            if(sum == target) {
                return new int[]
                        {left + 1, right + 1};
            }else if(sum > target) {
                right--;
            }else{
                left++;
            }
        }
        return new int[]{-1, -1};
    }
}
