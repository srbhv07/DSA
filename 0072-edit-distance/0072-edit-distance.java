class Solution {
    public int solve(String word1, String word2,int m , int n,int dp[][])
    {
        if(m ==  0)
        {
            return n;
        }

        if( n ==  0)
        {
            return m;
        }

        
        if(dp[m][n] != -1)
        {
            return dp[m][n];
        }

        if(word1.charAt(m-1) == word2.charAt(n-1))
        {
            dp[m][n] =  solve(word1,word2,m-1,n-1,dp);
        }
        else
        {
            int c1 = solve(word1,word2,m-1,n,dp);
            int c2 = solve(word1,word2,m-1,n-1,dp);
            int c3 =  solve(word1,word2,m,n-1,dp);

            dp[m][n] =  1 +  Math.min(c1,Math.min(c2,c3));
        }

        return dp[m][n];
    }
    public int minDistance(String word1, String word2) {
        int m = word1.length();
        int n = word2.length();

        int dp[][] = new int [m+1][n+1];

        for(int k = 0 ; k <= m ; k++)
        {
            Arrays.fill(dp[k],-1);
        }

        return solve(word1,word2,m,n,dp);
    }
}