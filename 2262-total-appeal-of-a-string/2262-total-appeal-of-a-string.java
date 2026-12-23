class Solution {
    public long appealSum(String s) {
        int arr[]=new int[26];
        Arrays.fill(arr,-1);
        long result=0;
        for(int i=0;i<s.length();i++){
            int ch=s.charAt(i)-'a';
            result+=(long)(i-arr[ch])*(s.length()-i);
            arr[ch]=i;
        }
        return result;
    }
}