class Solution {
    public int maxProfit(int[] prices) {
        int buy = 0;
        int profit = 0;
        for (int right = 1; right < prices.length; right++){
            if (prices[right] < prices[buy]){
                buy = right;
            } else {
                profit = Math.max(profit, prices[right] - prices[buy] );
            }

        }     
        
        return profit;
    }
}
