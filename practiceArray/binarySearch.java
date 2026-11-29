public class binarySearch {
    public static int search(int numbers[], int key){
        int n=numbers.length;
        int start=0, end=n-1;
        while(start<=end){
            int mid=start+(end-start)/2;
            if(numbers[mid]==key){
                return mid;

            }
            if(numbers[mid]<key){
                start=mid+1;
            }else{
                end=mid-1;
            }

        }
        return -1;
    }
    public static void main(String[] args) {
        int arr[]={2,4,6,8,10,12,14,16};
        int key=20;
        System.out.println(search(arr, key));
        
    }
}
