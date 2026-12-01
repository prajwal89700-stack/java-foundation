import java.util.Arrays;
import java.util.Scanner;

public class ScannerDrill {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        int[][] pairs = new int[m][2];
        for(int i = 0; i < pairs.length; i++){
            pairs[i][0] = sc.nextInt();
            pairs[i][1] = sc.nextInt();
        }
        Arrays.sort(pairs);
    }
    public static void scannerDrill(int[][] n){

    }
}
