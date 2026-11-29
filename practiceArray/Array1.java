public class Array1 {
    static int linearSearch(int numbers[], int key){
        int n=numbers.length;
        for (int i = 0; i <n; i++) {
            if(numbers[i]==key){
                return i; 
        }
       
         }
         return -1;
    }

    public static void main(String[] args) {
        int numbers[]={2,4,8,10,12,14,16};
        int key=20;

        int indx= linearSearch(numbers, key);

        if(indx  ==-1){
            System.out.println("index not found");
        }
        else{
            System.out.println("index found at :"+indx);
        }
        //  System.out.println(indx);
        // System.out.println(linearSearch(numbers, key));
          
    }
}
