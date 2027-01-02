class Solution {
    public void solve (int[] nums,ArrayList<Integer> curr, List<List<Integer>> res, int idx )
    {
        int n = nums.length;
        if(idx == n)
        {
            res.add(new ArrayList<>(curr));
            return;
        }
        curr.add(nums[idx]);
        solve(nums,curr,res,idx + 1);
        curr.remove(curr.size() - 1);
        solve(nums,curr,res,idx + 1);
    }

    public List<List<Integer>> subsets(int[] nums) {
        ArrayList<Integer> curr = new ArrayList<>();
        List<List<Integer>> res = new ArrayList<>();
        solve(nums,curr,res,0);
        return res;
    }
}