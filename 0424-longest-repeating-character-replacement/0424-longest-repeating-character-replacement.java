class Solution {
    public int characterReplacement(String s, int k) {
        int l=0;
        int r=0;
        int maxlen=0;
        int maxf=0;
        int arr[]= new int[26];
        while(r<s.length()){
            char ch=s.charAt(r);
            arr[ch-'A']++;
            maxf=Math.max(maxf,arr[ch-'A']);
            while((r-l+1)-maxf>k){
                arr[s.charAt(l)-'A']--;
                maxf=0;
                for(int i=0;i<arr.length;i++){
                    maxf=Math.max(maxf,arr[i]);
                }
                l++;
            }
            if((r-l+1)-maxf<=k){
                maxlen=Math.max(maxlen,(r-l+1));
            }
            r++;
        }
        return maxlen;
    }
}