import java.util.Scanner;
import java.util.*;

public class ColdDrill2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] Id = new int[n];
        for(int i = 0; i < n; i++){
            Id[i] = sc.nextInt();
        }
        System.out.println(coldDrill2(Id));
    }
    public static String coldDrill2(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        for(int id : nums) {
            if(set.contains(id)){
                return "ALERT";
            }else{
                set.add(id);

            }
        }
        return "SAFE";
    }
}
