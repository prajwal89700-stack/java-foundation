import java.util.*;
public class MovesZeros {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] nums = new int[n];
        for(int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }
        movesZeros(nums);
        System.out.println(Arrays.toString(nums));
    }
    public static void movesZeros(int[] nums) {
        int insertPos = 0;
        int temp = 0;
        for(int i = 0; i < nums.length; i++) {
            if(nums[i] != 0) {
                temp = nums[insertPos];
                nums[insertPos] = nums[i];
                nums[i] = temp;
                insertPos++;
            }
        }
    }
}
