class Solution {
    public int solve(String s, String t,int i , int j,int dp[][])
    {
        for(int k = 0 ; k <=i ; k++)
        {
            dp[k][0] = 1;
        }

        for(int k = 1 ; k <= j ; k++)
        {
            dp[0][k] = 0; // overwrites
        }

        for(int m = 1 ; m<= i ; m++ )
        {
            for(int n = 1 ; n <= j ; n++)
            {
                if(s.charAt(m-1) == t.charAt(n-1))
                {
                dp[m][n] =  dp[m-1][n-1] + dp[m-1][n];
                }
                else
                {
                dp[m][n] = dp[m-1][n];
                }
            }
        }

        return dp[i][j];
    }
    public int numDistinct(String s, String t) {
        int i = s.length();
        int j  = t.length();

        int dp[][] = new int [i+1][j+1];
        return solve(s,t,i,j,dp);
    }
}