


import java.util.ArrayList;
import java.util.Arrays;

public class margeOverlap {

       static ArrayList<ArrayList<Integer>> merge(int arr[][]){
        int n=arr.length;
        Arrays.sort(arr,(a,b)-> Integer.compare(a[0], b[0]));
        ArrayList<ArrayList<Integer>> res= new ArrayList<>();
            
        for (int i = 0; i < n; i++) {
            int start=arr[i][0];
            int end=arr[i][1];
            if (!res.isEmpty() && res.get(res.size()-1).get(1)>=start) {
                continue;   
            }
            for (int j = i+1; j < arr.length; j++) {
                if (arr[j][0]<=end) {
                    end=Math.max(end, arr[j][1]);

                    
                }
                
            }
            ArrayList<Integer> interval =new ArrayList<>();
            interval.add(start);
            interval.add(end);
            res.add(interval);

            
        }
        return res;

    }
    public static void main(String[] args) {
        int arr[][]={{7, 8}, {1, 5}, {2, 4}, {4, 6}};
         ArrayList<ArrayList<Integer>> res= merge(arr);

         for (ArrayList<Integer> interval : res) {
            System.out.println(interval.get(0)+" "+ interval.get(1));
            
         }
        
    }
}
