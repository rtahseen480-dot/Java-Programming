public class reverseArray {
    static void reverse(int arr[]){
        int n=arr.length;
        int first=0, last=n-1;
        while(first<last){
            int temp=arr[last];
            arr[last]=arr[first];
            arr[first]=temp;
            first++;
            last--;
        }
}
    public static void main(String[] args) {
        int arr[]={2,6,8,10,12,14};
        reverse(arr);
        int n=arr.length;
        for (int i = 0; i <n; i++) {
        
         System.out.print(arr[i]+" ");
      
        }
    }
}
