class Solution {
    public long appealSum(String s) {
        int arr[]=new int[26];
        Arrays.fill(arr,-1);
        long result=0;
        for(int i=0;i<s.length();i++){
            int ch=s.charAt(i)-'a';
            long left=i-arr[ch];
            long right=s.length()-i;

            result+=left*right;
            arr[ch]=i;
        }
        return result;
    }
}