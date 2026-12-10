import java.util.*;

public class RemoveElements {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] nums = new int[n];
        for( int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }
        int val = sc.nextInt();
        int k = removeElement(nums, val);
        System.out.println(k + "->" + Arrays.toString(Arrays.copyOf(nums, k)));
    }
    public static int removeElement(int[] nums, int val) {
        int insertPos = 0;
        for(int i = 0; i < nums.length; i++){
            if(nums[i] != val) {
                nums[insertPos]  = nums[i];
                insertPos++;
            }
        }
        return insertPos;
    }
}
