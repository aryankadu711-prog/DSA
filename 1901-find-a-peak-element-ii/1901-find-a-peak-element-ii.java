class Solution {
    public int[] findPeakGrid(int[][] mat) {
        int low=0;
        int high=mat[0].length-1;
        while(low<=high){
            int mid=low+(high-low)/2;
            int maxrow=indx(mat,mat.length,mat[0].length,mid);
            int left=mid-1>=0? mat[maxrow][mid-1]:-1;
            int right=mid+1<=high? mat[maxrow][mid+1]:-1;
            if(mat[maxrow][mid]>left && mat[maxrow][mid]>right){
                return new int[]{maxrow, mid};
            }
            else if(left>mat[maxrow][mid]){
                high=mid-1;
            }
            else{
                low=mid+1;
            }

        }
        return new int[]{-1, -1};
    }
    public int indx(int mat[][], int n , int m, int mid){
        int max=-1;
        int idx=-1;
        for(int i=0;i<n;i++){
            if(mat[i][mid]>max){
                idx=i;
                max = mat[i][mid];
            }
        }
        return idx;
    }
}