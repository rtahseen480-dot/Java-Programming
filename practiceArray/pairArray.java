public class pairArray {
    static void pair(int arr[]){
        int tp=0;
        int n=arr.length;
        for(int i=0; i<n-1; i++){
            int curr=arr[i];
            for(int j=i+1; j<n; j++){
              System.out.print("("+curr +","+arr[j]+")");
              tp++;
            }
           
            System.out.println();
        }
         System.out.println("total pair: " +tp);
    }
    public static void main(String[] args) {
        int arr[]={2,4,6,8,10};
        pair(arr);
        
    }
}
