class Solution {
    public List<List<Integer>> combinationSum3(int k, int n) {
        int candidates[]={1,2,3,4,5,6,7,8,9};
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> nums = new ArrayList<>();
        solve(candidates, 0,n,k, ans, nums);
        return ans;
    }
    public void solve(int[] candidates, int idx, int target,int count, List<List<Integer>> ans, List<Integer> nums) {
        if (count==0&&target == 0) {
            ans.add(new ArrayList<>(nums));
            return;
        }
         if (count == 0 || target == 0) {
            return;
        }
        for (int i = idx; i < candidates.length; i++) {
            if (count<0 || candidates[i] > target) {
                break;
            }
            nums.add(candidates[i]);
            count--;
            solve(candidates, i + 1, target - candidates[i],count, ans, nums);
            count++;
            nums.remove(nums.size() - 1);

        }
    }
}