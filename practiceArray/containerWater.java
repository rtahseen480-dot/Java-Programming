public class containerWater {

    public static int maxWater(int arr[]){
        int n=arr.length;
         int maxArea=0;
         int left=0;

         int right=n-1;
         while (left<right) {
            int widht=right-left;
            int height=Math.min(arr[left], arr[right]);
            int area=height*widht;
            maxArea=Math.max(area, maxArea);
            if (arr[left]<arr[right]) {
                left++;
                
            }else{
                right--;
            }
            
         }

        return maxArea;
    }
    public static void main(String[] args) {
        int arr[]={1,8,6,2,5,4,8,3,7};
        System.out.println(maxWater(arr));

        
    }
}
