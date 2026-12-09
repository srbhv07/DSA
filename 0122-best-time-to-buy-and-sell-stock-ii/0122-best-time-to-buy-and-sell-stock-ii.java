class Solution {
    public int solve(int[] prices,int idx,int buy,int dp[][])
    {
        int profit = 0;
        int take = 0;
        int nottake = 0;
        int n = prices.length;

        dp[n][0] = dp[n][1] = 0;
 
        for(idx  = n-1 ; idx >= 0 ; idx --)
        {
            for( buy = 1 ; buy >= 0 ; buy --)
            {
            if(buy == 1)
            {
            take = -prices[idx]  + dp[idx+1][0];

            nottake = dp[idx +1][1];
            }
            else
            {
            take = prices[idx] + dp[idx +1][ 1];

            nottake = dp[idx +1] [0];


            }

            profit =  Math.max(take,nottake);

            dp[idx][buy] = profit;

            
        
            }
        }  

        return dp[0][1];     
    }
    public int maxProfit(int[] prices) {
        int n = prices.length;
        int dp[][] = new int[n+1][2];
        return solve(prices,0,1,dp);
    }
}