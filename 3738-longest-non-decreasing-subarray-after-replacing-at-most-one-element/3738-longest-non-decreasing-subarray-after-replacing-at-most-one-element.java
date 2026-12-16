class Solution {
    public int longestSubarray(int[] nums) {
        int n=nums.length;
        int result=0;
        int j=0;
        int i=0;
        int prevlen=0;
        while(i<n){
            j=i;
            while(j+1<n && nums[j]<=nums[j+1]){
                j++;
            }
            int len=j-i+1;
            result=Math.max(result,Math.min(len+1,n));
            if(i>=2){
                boolean leftmerge=nums[i-2]<=nums[i];
                boolean currmerge=(i+1 < n) && nums[i-1]<=nums[i+1];
                if(leftmerge||currmerge){
                    result=Math.max(result,len+prevlen);
                }
            }
            prevlen=len;
            i=j+1;
        }
        return result;
    }
}