class Solution {
    public int maxDepth(String s) {

        int n = s.length();
        int cnt = 0;
        int ans= 0;


        for(int i = 0 ; i < n ; i++)
        {
            char ch = s.charAt(i);
            if(ch == '(')
            {
                cnt+=1;
            }

            if(ch == ')')
            {
                ans = Math.max(cnt,ans);
                cnt-=1;
            }
        }
        return ans;
    }
}