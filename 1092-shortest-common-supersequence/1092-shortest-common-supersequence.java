class Solution {
    public int solve(String str1, String str2,int i , int j,int dp[][])
    {
        int m = str1.length();
        int n  = str2.length();


        if(i == 0 || j == 0 )
        {
            return 0;
        }

        if(dp[i][j] != -1)
        {
            return dp[i][j];
        }

        if(str1.charAt(i-1) == str2.charAt(j-1))
        {
           return dp[i][j] = 1  + solve(str1,str2,i-1,j-1,dp);
        }

         return dp[i][j] = Math.max(
            solve(str1, str2,i - 1,j,dp),
            solve(str1, str2,i, j- 1,dp)
            );
    
    }
    public String shortestCommonSupersequence(String str1, String str2) {
        StringBuilder sb = new StringBuilder();

        int m = str1.length();
        int n = str2.length();


        int dp[][] = new int [m+1][n+1];

        for(int i = 0 ; i <= m ; i++)
        {
            Arrays.fill(dp[i],-1);
        }

        solve(str1,str2,m,n,dp);

        int i = m;
        int j = n;

        while(i > 0 && j > 0)
        {
            if(str1.charAt(i-1) ==  str2.charAt(j-1))
            {
                sb.append(str1.charAt(i-1));
                i--;
                j--;
            }
            else if(dp[i-1][j] > dp[i] [j-1])
            {
                sb.append(str1.charAt(i-1));
                i--;
            }
            else
            {
                sb.append(str2.charAt(j-1));
                j--;
            }
        }

        while(i > 0 )
        {
            sb.append(str1.charAt(i -1 ));
            i--;
        }

        while(j > 0)
        {
            sb.append(str2.charAt(j -1 ));
            j--;
        }


        return sb.reverse().toString();
    }
}