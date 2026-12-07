public class kthSmallest {

    static int quickSelect(int arr[], int low, int high, int k){

        int pivot=arr[high];
        int i=low;
        for (int j = low; j <high; j++) {
            if (arr[j]<=pivot) {
                int temp=arr[i];
                arr[i]=arr[j];
                arr[j]=temp;
                i++;
                
            }
            
        }
        int temp=arr[i];
        arr[i]=arr[high];
        arr[high]=temp;
        if (i==k) {
            return arr[i];
            
        }
        if (i>k) {
            return quickSelect(arr, low, i-1, k);
            
        }
        return quickSelect(arr, i+1, high, k);


        // return quickSelect(arr, 0, arr.length-1, k-1);
    }
    
    public static void main(String[] args) {
        int arr[]={10, 5, 4, 3, 48, 6, 2, 33, 53, 10};
        int k=4;
        int high=arr.length-1;
        System.out.println(quickSelect(arr, 0, high, k-1));
        
    }
}
