class Solution {
    public int countGoodArrays(int[] nums) {
        int MOD = (int) 1e9 + 7;
        int n = nums.length;

        int dp[][] = new int [n][102];

        for(int v = 1 ; v <= nums[0] ;v++)
        {
            dp[0][v]  = 1;
        }

        for(int i = 1 ; i < n ; i++)
        {
            for(int v = 1 ; v <= nums[i] ; v++)
            {
                int take = dp[i-1][v-1];
                int nottake = (int)(((long)dp[i-1][v] +dp[i-1][v+1])% MOD);
                dp[i][v] = (take + nottake)%MOD;
            }
        }

        long ans = 0;

        for(int v = 0 ; v <= 100 ; v++)
        {
            ans = (ans + dp[n-1][v]) % MOD;
        }

        return (int) ans;
    }
}