class Solution {
    public boolean detectCapitalUse(String word) {
        int up=0;
        for(int i=0;i<word.length();i++){
            if(word.charAt(i)>=65 &&word.charAt(i)<=90){
                up++;
            }
        }
        if(up==word.length()) return true;

        if(up==0)return true;
        if(up==1 && word.charAt(0)>=65 &&word.charAt(0)<=90) return true;

        return false;
    }
}