import java.util.*;

public class MapRevision {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        String[] words = new String[n];
        for(int i = 0; i < n; i++) {
            words[i] = sc.next();
        }

        System.out.println(countWords(words));
    }
    public static Map<String, Integer> countWords(String[] words) {

            Map<String, Integer> map = new HashMap<>();
            for (String w : words) {
                map.put(w, map.getOrDefault(w, 0) + 1);
            }
            return map;
        }
    }

