class Solution {
    public int reverse(int n)
    {
        int reverse = 0;
        while(n!=0)
        {
            int digit = n%10;
            reverse = reverse * 10 + digit;
            n /= 10;

            
        }
        return reverse;
    }
    public int findMirrorException(int[] nums) {
        int n = nums.length;
        HashSet<Integer>set = new HashSet<>();

        for(int i = 0 ; i < n ; i++)
        {
            set.add(nums[i]);
        }

        int j = 0;
        while(j < n )
        {
            int temp = reverse(nums[j]);
            if(set.contains(temp))
            {
                j++;
            }
            else
            {
                return nums[j];
            }
        }
        return -1;
        
    }
}