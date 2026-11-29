public class subArray {

    static void subArray1(int arr[]){
      
         int currSum=0;
         int maxSum=Integer.MIN_VALUE;
        int n=arr.length;

        int prefix[]=new int[n];
        prefix[0]=arr[0];
         for(int i=1; i<prefix.length; i++){
            prefix[i]=prefix[i-1]+arr[i];

         }
        for(int i=0; i<n; i++){
            int start=i;
        
            for(int j=i; j<n; j++){
                int end=j;
                currSum= start==0 ? prefix[end] :prefix[end]-prefix[start-1];
               
                  if(maxSum<currSum){
                    maxSum=currSum;
                  }  
    
            } 
             
        }
         System.out.print("maxSum : "+maxSum);
          
    }

    public static void kadanes(int numbers[]){
        int ms=Integer.MIN_VALUE;
        int cs=0;
        int n=numbers.length;
        for (int i = 0;i < n; i++) {
            cs+=numbers[i];
            if(cs<0){
                cs=0;
            }
            ms=Math.max(cs,ms); 
        }
        System.out.println("maxSum sum :" +ms);

    }
    public static void main(String[] args) {
        int numbers[]={1,-2,6,-1,3};

          kadanes(numbers);;
  
    }
}
