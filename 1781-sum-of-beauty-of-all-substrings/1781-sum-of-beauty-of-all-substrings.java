class Solution {
    int max(int nums[])
    {
        int n = nums.length ;
        int mx = Integer.MIN_VALUE;
        for(int i = 0 ; i < n ; i++)
        {
            if(nums[i] > mx)
            {
                mx = nums[i];
            }
        }

        return mx;
    }
    int min(int nums[])
    {
        int n = nums.length ;
        int mn = Integer.MAX_VALUE;
        for(int i = 0 ; i < n ; i++)
        {
            if(nums[i] < mn && nums[i] > 0)
            {
                mn = nums[i];
            }
        }

        return mn;
    }
    public int beautySum(String s) {
        int n = s.length();
        int res = 0;

        
        for(int m = 0 ; m < n ; m++)
        {
            int arr[] = new int[26];
            int p = m;
            int q = m + 1;
            int i = m;
            int ans = 0;
            while(i < n)
            {
                
                arr[s.charAt(i) - 'a']++;
                int mx = max(arr);
                int mn = min(arr);
                ans = mx - mn;
                res = res + ans;
                i++;

            }

            

        }
        return res;
    }
}