class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        int n = word.length();
        int k = chars.length();
        int ans = 0;
        HashMap<Character, Integer> map = new HashMap<>();
        for(int i = 0 ; i < n ; i++)
        {
            char ch = word.charAt(i);
            map.put(ch,map.getOrDefault(ch,0)+1);
        }

        for(int j = 0 ; j < k ; j++)
        {
            int limit = limits[j];
            int x = map.getOrDefault(chars.charAt(j),0);
            if(x > limit)
            {
               ans+= Math.min(limit,x);
            }
            else
            {
                ans+= x ;
            }
            
        }


        return ans;
        
    }
}