

public class pairSum {

    public static boolean  pSum(int arr[], int tar){
        int n=arr.length;
        int i;

        for ( i = 0; i < n-1; i++) {
            if (arr[i]>arr[i+1]) {
                break;
                
            }
        }
            int l=(i+1)%n;
            int r=i;
    
            while (l !=r) {
                if (arr[l]+arr[r]==tar) {
                    return true;
                    
                }
                if (arr[l]+arr[r]<tar) {
                     l=(l+1)%n;
                }
             else  {
                        r=(r-1+n)%n;
                        
                     }
                    
                }
                
      return false;
    }
    public static void main(String[] args) {
        int arr[]={11,15,6,8,9,10};
        int tar=16;
        if (pSum(arr, tar)) {
            System.out.println("true");
            
        }else{
            System.out.println("false");
        }
       
       
    }
}
