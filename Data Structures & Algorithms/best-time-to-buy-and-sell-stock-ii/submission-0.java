class Solution {
    public int maxProfit(int[] prices) {

        int profit=0;           // 

    for(int i=1;i<prices.length;i++){       //Start from second day
        if(prices[i]>prices[i-1]){              // If todays price is higher than yesterday 
            profit +=prices[i]-prices[i-1];         // Add difference to the profit
        }
    }
    return profit;
        
    }
}