class Solution {
    public int scoresSum(int[] nums) {
        int n = nums.length;
        int res = 0;
        for(int i = 0 ; i < n ; i++)
        {
            HashMap<Integer,Integer> map = new HashMap<>();
            int num = nums[i];

            do{
                
            int digit = num % 10;
            
            map.put(digit,map.getOrDefault(digit,0)+1);

            num = num / 10;    
            }while(num > 0);



        for(int key  : map.keySet())
        {
            if(map.get(key) >= 2)
            {
                res += key * map.get(key);
            }
        }    
        }
        


        return res;
    }
}