class Solution {
    public String removeOuterParentheses(String s) {
        int cnt = 0;
        int n = s.length();

        StringBuilder sb = new StringBuilder("");

        for(int i = 0 ; i < n  ; i++)
        {
            char ch = s.charAt(i);
            if(ch == '(' && cnt > 0 )
            {
                sb.append('(');
            }
            if(ch == '(' )
            {
                cnt +=1;
            }
            if(ch == ')' )
            {
                cnt-=1;
            }

            if(ch == ')' && cnt > 0)
            {
                sb.append(')');
            }

        }
        System.out.print(sb);
        return sb.toString();
    }
}