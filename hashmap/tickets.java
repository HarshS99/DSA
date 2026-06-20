package hashmap;

import java.util.HashMap;

public class tickets {

    public static String getStart(HashMap<String, String> tic){
        HashMap<String, String> rev = new HashMap<>();
        for (String key : tic.keySet()) {
            rev.put(tic.get(key), key);
        }
        for (String key : tic.keySet()) {
            if (!rev.containsKey(key)) {
                return key;
            }
        }
        return null;
    }
    public static void main(String[] args) {
        HashMap<String, String> tic = new HashMap<>();
        tic.put("chennai", "bangalore");
        tic.put("mumbai", "delhi");
        tic.put("goa", "chennai");
        tic.put("delhi", "goa");
        String start = getStart(tic);
        while (start != null) {
            System.out.print(start + " -> ");
            start = tic.get(start);
        }
        System.out.println("null");

    }
}