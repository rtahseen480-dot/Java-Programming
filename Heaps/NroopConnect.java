package Heaps;

import java.util.PriorityQueue;

public class NroopConnect {
    public static void main(String[] args) {
        int roops[]={2,3,3,4,6};
        PriorityQueue<Integer> pq= new PriorityQueue<>();
        for (int i = 0; i < roops.length; i++) {
            pq.add(roops[i]);

            
        }
        int cost=0;
        while (pq.size()>1) {
            int min=pq.remove();
            int min2= pq.remove();
            int sum=min+min2;
            cost+=sum;
            pq.add(sum);
            
        }
        System.out.println("cost of connecting n roops ="+cost);

    }
}
