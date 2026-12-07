package Heaps;

import java.util.PriorityQueue;

public class nearByCar {
    static class point implements Comparable<point> {
        int x;
        int y;
        int distSq;
        int idx;

        public point(int x, int y, int distSq, int i){
            this.x=x;
            this.y=y;
            this.distSq=distSq;
            this.idx=i;
        }
       @Override
       public int compareTo(point p2) {
        return Integer.compare(this.distSq, p2.distSq);
}

    }
    public static void main(String[] args) {
        int pts[][]={{3,3},{5,-1},{-2,4}};
        int k=2;

        PriorityQueue<point> pq = new PriorityQueue<>();
        for (int i = 0; i < pts.length; i++) {
            int distSq=pts[i][0]*pts[i][0]+pts[i][1]*pts[i][1];
            pq.add(new point(pts[i][0], pts[i][1],distSq,i));
            
        }
        //nearest k car
         for (int i = 0; i < k; i++) {
            point p=pq.remove();

            System.out.println("CAR("+ p.x +","+p.y+")");
            System.out.println("index=" +p.idx);
            
         }

    }
}
