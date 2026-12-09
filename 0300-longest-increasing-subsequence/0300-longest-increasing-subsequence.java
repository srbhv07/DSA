class Solution {
    public int solve(int[] arr,int idx,int prev,int dp[][])
    {
        int take = 0;

        if(idx ==  arr.length)
        {
            return 0;
        }

        if(dp[idx][prev + 1] != -1)
        {
            return dp[idx][prev+1];
        }

        if( prev == -1 || arr[idx]  > arr[prev])
        {
            
            take = 1 + solve(arr,idx+1,idx,dp);
        }

        int nottake = solve(arr,idx+1,prev,dp);

        dp[idx][prev +1 ] = Math.max(take,nottake);

        return dp[idx][prev + 1];
    }

    public int lengthOfLIS(int[] nums) {
        int n = nums.length;

        int dp[][] = new int[n][n+1];
        for(int i = 0 ; i< n ; i++)
        {
            Arrays.fill(dp[i],-1);
        }
        return solve(nums,0,-1,dp);


    }
}