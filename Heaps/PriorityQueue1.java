package Heaps;

import java.util.Collections;
import java.util.PriorityQueue;

public class PriorityQueue1 {

    static class Student implements  Comparable<Student>{
        String name;
        int rank;

        public Student(String name, int rank){
            this.name=name;
            this.rank=rank;

        } 
        @Override
        public int compareTo(Student s2){
            return this.rank-s2.rank;
        } 
    }
    public static void main(String[] args) {
        PriorityQueue<Student> pq= new PriorityQueue<>(Collections.reverseOrder());
        pq.add(new Student("tahseen", 10));
        pq.add(new Student("faheem", 14));
        pq.add(new Student("nadeem", 20));
        pq.add(new Student("intexar", 18));

        while (!pq.isEmpty()) {
            System.out.println(pq.peek().name+"->" + pq.peek().rank);
            pq.remove();
            // pq.poll();
            
        }
    }
}
