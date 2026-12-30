class Solution {
    public int numberOfSubstrings(String s) {
        int arr[]= new int[3];
        int l=0;
        int r=0;
        int count=0;
        int n=s.length();
        while(r<s.length()){
            char ch=s.charAt(r);
            arr[ch-'a']++;
            while(arr[0]>0&&arr[1]>0&&arr[2]>0){
                count+=n-r;
                arr[s.charAt(l)-'a']--;
                l++;
            }
            r++;
        }
        return count;
    }
}