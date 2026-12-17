class Solution {
    public int maxProduct(int[] nums) {
        int leftprod=1;
        int rightprod=1;
        int ans=nums[0];
        for(int i=0;i<nums.length;i++){
            leftprod=leftprod==0 ? 1:leftprod;
            rightprod=rightprod==0?1:rightprod;

            leftprod*=nums[i];
            rightprod*=nums[nums.length-i-1];

            ans=Math.max(ans,Math.max(leftprod,rightprod));
        }
        return ans;
    }
}