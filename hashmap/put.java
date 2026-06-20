package hashmap;

import java.util.HashMap;

public class put {
    public static void main(String[] args) {
        HashMap<String, Integer> map = new HashMap<>();
        map.put("apple", 1);
        map.put("banana", 2);
        map.put("orange", 3);
        System.out.println(map);
        System.out.println(map.get("apple"));
        System.out.println(map.containsKey("apple")); 
        System.out.println(map.remove("banana"));
        System.out.println(map);
        System.out.println(map.containsKey("banana"));
        System.out.println(map.size());
        System.out.println(map.isEmpty());
        System.out.println(map.keySet());
        System.out.println(map.values());
        map.clear();
        System.out.println(map);
    }
}
