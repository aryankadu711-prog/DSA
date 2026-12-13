class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> nums = new ArrayList<>();
        Arrays.sort(candidates);
        solve(candidates,0,target,ans,nums);
        return ans;
    }

    public void solve(int[] candidates,int idx, int target,List<List<Integer>>ans ,List<Integer> nums) {
        if (target == 0) {
            ans.add(new ArrayList<>(nums));
            return ;
        }
        for(int i = idx; i < candidates.length; i++) {

            if(candidates[i] > target) {
                break;
            }
            nums.add(candidates[i]);
            solve(candidates, i, target - candidates[i], ans,nums);
            nums.remove(nums.size() - 1);
        }
    }
}