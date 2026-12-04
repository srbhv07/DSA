class Solution {
    public boolean solve(String s, String p,int i , int j , Boolean dp[][])
    {
        if(j == 0 && i == 0)
        {
            return true;
        }

        //s = ""
        //p = "***"

        if( j == 0)
        {
            return false;
        }

        if(i == 0)
        {
            for(int k = 0; k < j; k++)
            {
            if(p.charAt(k) != '*')
                {
                return false;
                }
            }
                return true;
        }
        

        if(dp[i][j] != null)
        {
            return dp[i][j];
        }


        if(s.charAt(i-1) == p.charAt(j-1) || p.charAt(j-1) == '?')
        {
            return dp[i][j] =  solve(s,p,i-1,j-1,dp);   
        }

        if(p.charAt(j-1) == '*')
        {
            return dp[i][j] =  solve(s,p,i,j-1,dp) || solve(s,p,i-1,j,dp);
        }

        return dp[i][j] = false;
    }
    public boolean isMatch(String s, String p) {
        int i = s.length();
        int j = p.length();

        Boolean dp[][] = new Boolean[i+1][j+1];

        for(int k = 0 ; k < i ; k++)
        {
            Arrays.fill(dp[k],null);
        }
        return solve(s,p,i,j,dp);

    }
}