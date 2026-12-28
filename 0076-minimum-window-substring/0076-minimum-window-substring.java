class Solution {
    public String minWindow(String s, String t) {
        int need[] = new int[128];
        for (char c : t.toCharArray())
             need[c]++;
        int missing = t.length();
        int start = 0,left =0;
        int n = s.length(), best = Integer.MAX_VALUE;
        for ( int right = 0 ; right < n ;right++){
            if (need[s.charAt(right)]-->0)missing--;
            while ( missing == 0){
                if (right-left+1<best){
                    best = right - left +1;
                    start = left;
                }
                if (++need[s.charAt(left++)]>0) missing++;

            }
        }
        return best == Integer.MAX_VALUE?"":s.substring(start,start+best);
    }
}