package hashing;

import java.util.HashMap;

public class hashmapPut {
    public static void main(String[] args) {
        HashMap<String, Integer> hm= new HashMap<>();
        //insert put(key , value)
        hm.put("india", 120);
        hm.put("china", 150);
        hm.put("nepal", 50);
    //   System.out.println(hm);

        //get(key);
        // int population= hm.get("india");
        // // System.out.println(population);
        // System.out.println(hm.get("indonesia"));

        //containsKey(key);
        // boolean population1= hm.containsKey("us");
        // System.out.println(population1);


          //remove(key)
          int population2=hm.remove("india");

          System.out.println(population2);

          System.out.println(hm);
          System.out.println(hm.size());
           
          hm.clear();
          System.out.println(hm.isEmpty());

          System.out.println(hm.clone());

    }
}
 