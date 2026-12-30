class Solution {
    public int numberOfSubarrays(int[] nums, int k) {
        return func(nums,k)-func(nums,k-1);
    }
    public boolean isodd(int n){
        if(n%2==0){
            return false;
        }
        return true;
    }
    public int func(int nums[], int k){
        if(k<0)return 0;
        int l=0;
        int r=0;
        int n=nums.length;
        int cnt=0;
        int t=0;
        while(r<n){
            if(isodd(nums[r])){
                t++;
            }
            while(l<r &&t>k){
                if(isodd(nums[l])){
                    t--;
                }
                l++;
            }
            if(k>=t){
                cnt+=(r-l+1);
            }
            r++;
        }
        return cnt;
    }
}