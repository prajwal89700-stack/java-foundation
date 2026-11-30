import java.util.Arrays;
import java.util.Scanner;

public class Mock2Q2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[][] tasks = new int[n][2];
        for( int i = 0; i < n; i++){
            tasks[i][0] = sc.nextInt();
            tasks[i][1] = sc.nextInt();
        }
        System.out.println(maxTasks(tasks));
    }
    public static int maxTasks(int[][] tasks){
        Arrays.sort(tasks, (a, b) -> Integer.compare(a[1], b[1]));
        int count = 1;
        int lastEnd = tasks[0][1];
        for(int i = 1; i < tasks.length; i++){
            if(tasks[i][0] >= lastEnd) {
                count++;
                lastEnd = tasks[i][1];
            }
        }
        return count;
    }
}
