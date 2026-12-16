class Solution {
    public int beautifulSubsets(int[] nums, int k) {
        List<List<Integer>> res= new ArrayList<>();
        List<Integer> curr= new ArrayList<>();
        solve(res,curr,nums,0,k);
        return res.size()-1;
    }
    public void solve(List<List<Integer>> res, List<Integer> curr, int nums[], int idx,int k){
        if(idx>=nums.length){
            res.add(new ArrayList<>(curr));
            return;
        }

        //not take
        solve(res,curr,nums,idx+1,k);

        //take
        if(!curr.contains(nums[idx]-k) &&!curr.contains(nums[idx]+k) ){
            curr.add(nums[idx]);
            solve(res,curr,nums,idx+1,k);
            curr.remove(curr.size()-1);
        }
    }
}