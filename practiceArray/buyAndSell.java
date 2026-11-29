public class buyAndSell{

    static int buySell(int prices[]){
        int n=prices.length;
        int buyPrices=Integer.MAX_VALUE;
        int maxProfit=0;
        for(int i=0; i<n ; i++){
            if(buyPrices<prices[i]){

            int profit=prices[i]-buyPrices;
            maxProfit=Math.max(maxProfit, profit);

            }else{
                buyPrices=prices[i];
            }
        }
        return maxProfit;


    }
    public static void main(String[] args) {
        int prices[]={7,1,5,3,6,4};
        System.out.println(buySell(prices));
        
    }
    
}
