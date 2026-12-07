public class permutation {
    public static void permutation1(int arr[]){
        int n=arr.length;
        int pivot=-1;
        for(int i=n-2; i>=0; i--){
            if(arr[i]<arr[i+1]){
                pivot=i;
                break;
            }
        }
        if(pivot !=-1){
        for(int i=n-1; i>pivot; i--){
            if (arr[i]>arr[pivot]) {
                int temp=arr[i];
                arr[i]=arr[pivot];
                arr[pivot]=temp;
                break;
                
            }

        }
    }
    int left=pivot+1;
    int right=n-1;
    while (left<right) {
        int temp=arr[left];
        arr[left]=arr[right];
        arr[right]=temp;
        left++;
        right--;
        
    }

    }
   public static void main(String[] args) {
    int arr[]={1,2,3};
    permutation1(arr);
    for(int ele:arr){
        System.out.print(ele+" ");
    }
   }

}
