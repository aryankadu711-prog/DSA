class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long[] sum = new long[n];
        sum[0] = nums[0];
        for(int i = 1 ; i < n ; i++){
            sum[i] = sum[i - 1] + nums[i];
        }
        long min = Long.MAX_VALUE;
        int idx = 0;
        for(int i = 0 ; i < n ; i++){
            long first = sum[i] / (i + 1);
            long second = 0L;
            if(i < n - 1) second = (sum[n - 1] - sum[i])/(n - i - 1);
            long diff = Math.abs(first - second);
            if(diff == 0L) return i;
            if(diff < min){
                min = diff;
                idx = i;
            }
        }
        return idx;
    }
}