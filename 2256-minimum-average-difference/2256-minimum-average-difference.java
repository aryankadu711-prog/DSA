class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n=nums.length;
        if (n==1) return 0;
        long sum=0;
        long sum1=nums[0];
        for(int i=1;i<nums.length;i++){
            sum+=nums[i];
        }
        int idx = 0;
        long count = Long.MAX_VALUE;
        int count1 = 1;
        int count2 = n - 1;
        for(int i=0;i<n;i++){
            long sub = Math.abs(sum1 / count1 -(count2 == 0 ? 0 : sum / count2));
            if(count>sub){
                idx=i;
                count=sub;
            }
            count1++;
            count2--;
            if(i+1<n){
                sum1+=nums[i+1];
                sum-=nums[i+1];
            }
        }
        return idx;
    }
}