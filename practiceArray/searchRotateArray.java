public class searchRotateArray {

    public static int searchArray(int arr[], int tar, int left , int right){
        if (left>right) {
            return -1;
            
        }
        //to overflow decrease
        int mid=left+(right-left)/2;
        if (arr[mid]==tar) {
            return mid;
            
        }
        // left array are sorted
        if (arr[left] <= arr[mid]) {
        if (arr[mid]<=tar && tar<=arr[mid]) {
            return searchArray(arr, tar, left, mid-1);
            
        }else{
            return searchArray(arr, tar, mid+1, right);

        }
    }

        //right array sorted
        if (arr[mid]<tar && tar<=arr[right]) {
            return searchArray(arr, tar, mid+1, right);
            
        }else{
            return searchArray(arr, tar, left, mid-1);
        }
      
    }
    


    //     int n=arr.length;
    //     for (int i = 0; i < n; i++) {
    //         if (arr[i]==tar) {
    //             return i;
                
    //         }
            
    //     }
    //     return -1;
    // }
    
    public static void main(String[] args) {
        int arr[]={4,5,6,7,0,1,2};
        int tar=8;
        int n=arr.length;
        int left=0;
        int right=n-1;
        System.out.println(searchArray(arr, tar,left, right));
    }
}
