class Solution {
    public List<List<Integer>> combine(int n, int k) {
        List<List<Integer>> res=new ArrayList<>();
        List<Integer> curr= new ArrayList<>();
        int nums[]= new int[n];
        for(int i=0;i<n;i++){
            nums[i]=i+1;
        }
        solve(nums,0,res,curr,k);
        return res;
    }
    public void solve(int nums[],int idx,List<List<Integer>> res, List<Integer> curr,int k){
        if(curr.size()==k){
            res.add(new ArrayList<>(curr));
            return;
        }
        for(int i=idx;i<nums.length;i++){
            curr.add(nums[i]);
            solve(nums,i+1,res,curr,k);
            curr.remove(curr.size()-1);
        }
    }
}