class Solution {
     public int solve(int[] prices,int idx,int buy,int cnt ,int dp[][][])
    {
        int profit = 0;
        int take = 0;
        int nottake = 0;
        int ans = 0;


        if(cnt == 0)
        {
            return ans;
        }


        if(idx == prices.length)
        {
            return 0;
        }


        if(dp[idx][buy][cnt] != -1)
        {
            return dp[idx][buy][cnt];
        }

        if(buy == 1)
        {
            take = -prices[idx]  + solve(prices,idx +1 , 0,cnt,dp);

            nottake = solve(prices,idx +1 , 1,cnt,dp);
        }
        else
        {
            take = prices[idx] + solve(prices,idx +1 , 1,cnt- 1,dp);

            nottake = solve(prices,idx +1 , 0,cnt,dp);


        }

        profit =  Math.max(take,nottake);


        ans += profit;

        dp[idx][buy][cnt] = ans;

        return dp[idx][buy][cnt];
        
    }
    public int maxProfit(int k, int[] prices) {
        int n = prices.length;
        int dp[][][] = new int [n][2][k+1];

        for(int i = 0; i < n; i++)
        {
        for(int j = 0; j < 2; j++)
            {
                Arrays.fill(dp[i][j], -1);
            }
        }
         return solve(prices,0,1,k,dp);
    }
}