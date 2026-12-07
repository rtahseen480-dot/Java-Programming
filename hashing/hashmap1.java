package hashing;

import java.util.HashMap;
import java.util.Set;

public class hashmap1 {
    public static void main(String[] args) {
        HashMap<String,Integer> hm= new  HashMap<>();
        hm.put("india",100);
         hm.put("china",150);
          hm.put("us",50);
           hm.put("=nepal",6);
            hm.put("indonesia",6);

            //iterate
           Set<String>keys = hm.keySet();
           System.out.println(keys);
           for (String k : keys) {
            System.out.println("key= "+k + "Value=" +hm.get(k));
            
           }
    }
}
