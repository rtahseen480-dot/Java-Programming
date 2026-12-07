package hashing;

import java.util.TreeSet;

public class hashset1 {

   
    public static void main(String[] args) {
         TreeSet<String> cities= new TreeSet<>();
         cities.add("delhi");
          cities.add("mumbai");
           cities.add("hyderabad");
            cities.add("pune");

            // Iterator it= cities.iterator();
            // while (it.hasNext()) {
            //     System.out.println(it.next());
                
            // }   

            //advanced loop 
            // cities.remove("delhi");
            // for (String city : cities) {
            //     System.out.println(city);

                
            // }
            System.out.println(cities);

    }
}
