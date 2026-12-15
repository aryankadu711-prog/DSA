class Solution {
    public List<List<Integer>> findSubsequences(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> curr = new ArrayList<>();
        backtrack(nums, 0,  result,curr);
        return result;
    }
    public void backtrack(int nums[], int idx,List<List<Integer>> result,List<Integer> curr ){
        if(curr.size()>1){
            result.add(new ArrayList<>(curr));
        }
        HashSet<Integer> st = new HashSet<>();
        for(int i=idx;i<nums.length;i++){
            if ((curr.isEmpty() || nums[i] >= curr.get(curr.size()-1))&& !st.contains(nums[i])){
                curr.add(nums[i]);
                backtrack(nums,i+1,result,curr);
                curr.remove(curr.size()-1);
                st.add(nums[i]);
            }
        }
    }
}