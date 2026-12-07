package hashing;

import java.util.HashMap;
import java.util.LinkedHashMap;

public class linkHashMap {
    public static void main(String[] args) {
        LinkedHashMap<String, Integer> lhm= new LinkedHashMap<>();
        lhm.put("india", 100);
        lhm.put("china", 150);
        lhm.put("us", 50);
        lhm.put("nepal", 50);
        System.out.println(lhm);

        HashMap<String, Integer> hm= new HashMap<>();
        hm.put("india", 100);
        hm.put("china", 150);
        hm.put("us", 50);
        hm.put("nepal", 50);
        System.out.println(hm);

        

    }
}
