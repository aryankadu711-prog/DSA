class Solution {
    public void nextPermutation(int[] nums) {
        int pt=-1;
        for(int i=nums.length-1;i>0;i--){
            if(nums[i-1]<nums[i]){
                pt=i-1;
                break;
            }
        }
        if(pt!=-1){
            int swap=pt;
            for(int i=nums.length-1;i>pt;i--){
                if(nums[i]>nums[pt]){
                    swap=i;
                    break;
                }
            }
            int temp=nums[pt];
            nums[pt]=nums[swap];
            nums[swap]=temp;
        }
        reverse(nums,pt+1);
    }
    public void reverse(int nums[], int start){
        int left=start;
        int right=nums.length-1;
        while(left<right){
            int temp=nums[left];
            nums[left]=nums[right];
            nums[right]=temp;
            left++;
            right--;
        }
    }
}