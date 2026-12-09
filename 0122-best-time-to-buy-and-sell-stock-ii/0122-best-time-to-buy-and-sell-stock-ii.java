class Solution {
    public int solve(int[] prices,int idx,int buy,int dp[][])
    {
        int profit = 0;
        int take = 0;
        int nottake = 0;


        if(idx == prices.length)
        {
            return 0;
        }

        if(dp[idx][buy] != -1)
        {
            return dp[idx][buy];
        }

        if(buy == 1)
        {
            take = -prices[idx]  + solve(prices,idx +1 , 0,dp);

            nottake = solve(prices,idx +1 , 1,dp);
        }
        else
        {
            take = prices[idx] + solve(prices,idx +1 , 1,dp);

            nottake = solve(prices,idx +1 , 0,dp);


        }

        profit =  Math.max(take,nottake);

        dp[idx][buy] = profit;

        return dp[idx][buy];
        
    }
    public int maxProfit(int[] prices) {
        int n = prices.length;
        int dp[][] = new int[n][2];

        for(int i = 0 ; i < n ; i++)
        {
            Arrays.fill(dp[i],-1);
        }
        return solve(prices,0,1,dp);
    }
}