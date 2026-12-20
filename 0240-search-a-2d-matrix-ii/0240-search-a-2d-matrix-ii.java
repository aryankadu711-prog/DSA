class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        for(int arr[]: matrix){
            if(bs(arr,target)){
                return true;
            }
        }
        return false;
    }
    public boolean bs(int arr[], int target){
        int left=0;
        int right=arr.length-1;
        while(left<=right){
            int mid=left+(right-left)/2;
            if(arr[mid]<target){
                left=mid+1;
            }
            else if(arr[mid]>target){
                right=mid-1;
            }
            else{
                return true;
            }
        }
        return false;
    }
}