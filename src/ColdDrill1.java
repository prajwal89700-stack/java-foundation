import java.util.HashMap;
import java.util.Scanner;

public class ColdDrill1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        String[] words = new String[n];
        for(int i = 0; i < n; i++) {
            words[i] = sc.next();
        }
        String target = sc.next();
        System.out.println(coldDrill(words, target));
    }
    public static int coldDrill(String[] words, String target) {

        HashMap<String, Integer> map = new HashMap<>();
        for(String w : words) {
            map.put(w, map.getOrDefault(w, 0) + 1);
        }
        return map.getOrDefault(target, 0);
    }
}
