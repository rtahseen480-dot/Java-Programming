package Heaps;

import java.util.ArrayList;

public class insertHeap {
    static class heap{
        ArrayList<Integer> arr= new ArrayList<>();
        public  void add(int data){
            arr.add(data);
            int x=arr.size()-1;
            int par=(x-1)/2;
            while (x>0 && arr.get(x)<arr.get(par)) {
                //swap
                int temp=arr.get(x);
                arr.set(x, arr.get(par));
                arr.set(par, temp);

                //update index
                x=par;
                par=(x-1)/2;  
                
            }


        }
        public int peek(){
            if (isEmpty()) {
        return -1;
    }
            return arr.get(0);
        }

        private void heapify(int i){
            int left=2*i+1;
            int right=2*i+2;
            int minInd=i;
            if (left<arr.size() && arr.get(minInd)>arr.get(left)) {
                minInd=left;
                
            }
            if (right<arr.size() && arr.get(minInd)>arr.get(right)) {
                minInd=right;
            }
            if (minInd !=i) {
                int temp=arr.get(i);
                arr.set(i, arr.get(minInd));
                arr.set(minInd,temp);  
                heapify(minInd);    
            }
        }
        public int remove(){
            if (isEmpty()) {
        return -1;
    }

            int data=arr.get(0);
            //swap first and last
            int temp=arr.get(0);
            arr.set(0,arr.get(arr.size()-1));
          arr.set(arr.size()-1, temp);

          //delete last
          arr.remove(arr.size()-1);

          //heapify
          heapify(0);
          return data;
        }
        public boolean isEmpty() {
    return arr.size() == 0;
}
      
    }
       public static void main(String[] args) {
        heap h= new heap();
        h.add(3);
         h.add(5);
          h.add(2);
           h.add(9);
            h.add(7);
             System.out.println(h.arr);  
            System.out.println("peek="+h.peek());

            while (!h.isEmpty()){
                System.out.println(h.peek());
                h.remove();
                
            }
           
    }
}
