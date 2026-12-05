class Solution {
    public int maxProfit(int[] prices) {
        int k=1;
        int profit=0;
        int minPrice=prices[0];
        for(int i=0;i<prices.length;i++){
            if(prices[i]<minPrice){
               minPrice=prices[i];
            }
            int currentProfit=prices[i]-minPrice;
            profit=Math.max(profit,currentProfit);
        }
        return profit;
    }
}