
import java.util.ArrayList;
import java.util.List;


public class AllCombination {

    static void combination(int ind, int r, List<Integer> data, List<List<Integer>> result, int arr[]){
        int n=arr.length;
        if (data.size()==r) {
            result.add(new ArrayList<>(data));
            return;
            
        }
        for (int i = ind; i <n; i++) {
            data.add(arr[i]);
            combination(i+1, r, data, result, arr);
            data.remove(data.size()-1);
            
        }
    }

    static List<List<Integer>> combination2(int arr[], int r){
        int n=arr.length;
        List<List<Integer>> result=new ArrayList<>();

        List<Integer> data=new ArrayList<>();
        combination(0, r, data, result, arr);
        return result;
    }
    public static void main(String[] args) {
        int arr[]={1,2,3,4};
        int k=2;
        List<List<Integer>> res=combination2(arr, k);

        for (List<Integer>comb : res) {
            
                System.out.print(comb+" ");
                
            }
            System.out.println();
            
        }

    }