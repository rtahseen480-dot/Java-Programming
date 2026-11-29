public class maxArray {
    static int largest(int arr[]){
        int n=arr.length;
        int max=Integer.MIN_VALUE;
        int min=Integer.MAX_VALUE;
       
       for (int i = 0; i <n; i++) {
        if(arr[i]>max){
            max=arr[i];

        }
        if(arr[i]<min){
            min=arr[i];
        }
       }
        System.out.println("smallest value is :"+ min);
       return max;
      
    }
   
    public static void main(String[] args) {
        int arr[]={1,2,6,3,5};
        // System.out.println(smallest(number));
        System.out.println("largest value is : "+largest(arr));
      
        }
    }

