class Solution {
    public void sortColors(int[] nums) {
        int a=0;
        int b=0;
        int c=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]==0){
                a++;
            }
            else if(nums[i]==1){
                b++;
            }
            else{
                c++;
            }
        }
        int j=0;
        while(a>0){
            nums[j++]=0;
            a--;
        }
        while(b>0){
            nums[j++]=1;
            b--;
        }
        while(c>0){
            nums[j++]=2;
            c--;
        }
        
    }
}