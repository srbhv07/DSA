class Solution {
    public void solve(ArrayList<Character> curr ,ArrayList<String> res , int open , int close ,int n)
    {
        if(open == n && close == n )
        {
            StringBuilder sb = new StringBuilder();

            for(char ch : curr)
            {
                sb.append(ch);
            }   

            res.add(sb.toString());
            return  ;        
        }

        if(open < n )
        {
            curr.add('(');
            solve(curr,res,open + 1,close,n);
            curr.remove(curr.size() - 1);

      
            }

        if(close < open)
        {
            curr.add(')');
            solve(curr,res,open,close + 1,n);
            curr.remove( curr.size() - 1);
        }    
    }
    public List<String> generateParenthesis(int n) {
          ArrayList<String> res = new ArrayList<>();
          ArrayList<Character> curr = new ArrayList<>();


          solve(curr, res , 0 , 0 , n);
          return res;
    }
}