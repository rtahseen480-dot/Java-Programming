public class subArraySumDivisibleK {

    static int subArraySumDiv(int arr[], int k){
        int n=arr.length;
        int res=0;
        int start=-1;
        int end=-1;

        for (int i = 0; i < n; i++) {
            int sum=0;
            for (int j = i; j < n; j++) {
                sum=(sum+arr[j])%k;

            if (sum==0) {
                int len= j-i+1;
                if (len>res) {
                    res=len;
                    start=i;
                    end=j;

                    
                }
        }
    }
}

if (start !=-1) {
    System.out.print("longest subarray sum=["   );
    for (int i =start; i <= end; i++) {
        System.out.print(arr[i]+" ");
        
    }
    
}
        return res;
    }
    public static void main(String[] args) {
        int arr[]={2, 7, 6, 1, 4, 5};
        int k=3;

        // System.out.println(subArraySumDiv(arr, k));
        subArraySumDiv(arr, k);

    }
}
