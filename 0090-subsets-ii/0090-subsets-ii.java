class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        List<Integer> curr = new ArrayList<>();
        Arrays.sort(nums);
        backtrack(nums, curr, res, 0);
        return res;
    }
    public void backtrack(int nums[], List<Integer> curr, List<List<Integer>> res, int idx) {
        
        res.add(new ArrayList<>(curr));
        
        for(int i=idx;i<nums.length;i++){
            if(i>idx && nums[i]==nums[i-1]){
                continue;
            }
            curr.add(nums[i]);
            backtrack(nums, curr, res, i + 1);
            curr.remove(curr.size() - 1);
        }
    }
}