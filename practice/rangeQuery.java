package practice;

import java.util.ArrayList;

class Query{
    int L;
    int R;
    public Query(int L, int R){
        this.L=L;
        this.R=R;

    }
}
public class rangeQuery {
   static void printQuerySum(int arr[], int n, ArrayList<Query> q, int m){

   for (int i = 0; i <m; i++) {
    int L=q.get(i).L, R=q.get(i).R;

    int sum=0;
    for (int j = L; j <=R; j++) {
        sum+=arr[j];
    }
        System.out.println("sum of " +R+" "+ L+" "+sum);   
    }
   }
    public static void main(String[] args) {
        int arr[]={1, 1, 2, 1, 3, 4, 5, 2, 8};

        int n=arr.length;
        ArrayList<Query> q= new ArrayList<Query>();
        q.add(new Query(0,3));
         q.add(new Query(2,3));
          q.add(new Query(1,3));
          int m=q.size();
          printQuerySum(arr, n, q, m);

    }
}