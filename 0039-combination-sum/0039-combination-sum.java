class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> nums = new ArrayList<>();
        solve(candidates,0,target,ans,nums);
        return ans;
    }

    public void solve(int[] candidates,int idx, int target,List<List<Integer>>ans ,List<Integer> nums) {
        if (target == 0) {
            ans.add(new ArrayList<>(nums));
            return ;
        }
        if(target < 0 || idx >= candidates.length){
            return ;
        }
        nums.add(candidates[idx]);
        solve(candidates,idx,target-candidates[idx],ans,nums);
        nums.remove(nums.size()-1);

        solve(candidates,idx+1,target,ans,nums);
    }
}