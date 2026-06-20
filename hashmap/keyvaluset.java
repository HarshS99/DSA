package hashmap;
import java.util.*;

public class keyvaluset {
    public static void main(String[] args) {
        HashMap<String, Integer> map = new HashMap<>();
        map.put("apple", 1);
        map.put("banana", 2);
        map.put("orange", 3);
        System.out.println(map.keySet());
        System.out.println(map.values());
        Set<String> keys = map.keySet();
        System.out.println(keys);
        for (String k : keys) {
            System.out.println(k);
            System.out.println(map.get(k));
        }
    }
}
