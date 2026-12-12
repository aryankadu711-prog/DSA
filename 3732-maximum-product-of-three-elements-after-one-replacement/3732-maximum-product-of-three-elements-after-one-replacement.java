class Solution {
    public long maxProduct(int[] nums) {
        int max1=Integer.MIN_VALUE;
        int max2=Integer.MIN_VALUE;
        for(int i=0;i<nums.length;i++){
            int a=Math.abs(nums[i]);
            if(a>max1){
                max2=max1;
                max1=a;
            }
            else if(a>max2){
                max2=a;
            }
        }
        return (long)max1*max2*100000;
    }
}