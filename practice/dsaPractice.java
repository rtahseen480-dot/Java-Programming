package practice;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class dsaPractice {
     static void combination(int x, int r, List<Integer> data, List<List<Integer>> result, int arr[]){
        int n=arr.length;

        if (data.size()==r){
            result.add(new ArrayList<>(data));
            return;
        } 

        if (x>=n) {
            return;
            
        }
        data.add(arr[x]);
        combination(x+1, r, data, result, arr);
        data.remove(data.size()-1);
       while (x+1<n && arr[x]==arr[x+1]){
        x++;

       } 
       combination(x+1, r, data, result, arr);

     }
     static List<List<Integer>> findCombination(int arr[], int r){
        int n=arr.length;
        List<List<Integer>> result= new ArrayList<>();
         Arrays.sort(arr);
        List<Integer> data=new ArrayList<>();
       
        combination(0, r, data, result, arr);
     return result;
     }
    
    public static void main(String[] args) {
        int arr[]={1,2,3,4};
        int r=2;
        List<List<Integer>>res =findCombination(arr, r);
        for (List<Integer> l : res) {
            for(int num:l){
                System.out.print(num+" ");
            }
            System.out.println();   
        }  
    }
    }