class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> nums = new ArrayList<>();
        Arrays.sort(candidates);
        solve(candidates, 0, target, ans, nums);
        return ans;
    }

    public void solve(int[] candidates, int idx, int target, List<List<Integer>> ans, List<Integer> nums) {
        if (target == 0) {
            ans.add(new ArrayList<>(nums));
            return;
        }
        for (int i = idx; i < candidates.length; i++) {
            if (i > idx && candidates[i] == candidates[i - 1]) {
                continue;
            }
            if (candidates[i] > target) {
                break;
            }
            nums.add(candidates[i]);
            solve(candidates, i + 1, target - candidates[i], ans, nums);
            nums.remove(nums.size() - 1);

        }
    }
}