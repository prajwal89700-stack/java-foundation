import java.util.Arrays;
import java.util.Scanner;
import java.util.Arrays;

public class InfosysMinPlatformsScanner {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        int[] dep = new int[n];
        for(int i = 0; i < arr.length; i++){
            arr[i] = sc.nextInt();
        }
        Arrays.sort(arr);
        for(int i = 0; i < n; i++) {
            dep[i] = sc.nextInt();
        }
        System.out.println(minPlatforms(arr, dep));
    }
    public static int minPlatforms(int[] arr, int[] dep){
        int i = 0;
        int j = 0;
        int platforms = 0;
        int maxPlatforms = 0;
        while(i < arr.length && j < dep.length) {
            if(arr[i] <= dep[j]){
                platforms++;
                maxPlatforms = Math.max(maxPlatforms, platforms);
                i++;
            }else{
                platforms--;
                j++;
            }
        }
        return maxPlatforms;
    }
}
