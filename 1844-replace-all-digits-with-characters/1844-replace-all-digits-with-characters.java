class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder();

        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            if(Character.isLetter(ch)) {
                sb.append(ch);
            }
            else{
                char newchar= (char)(s.charAt(i-1)+(ch-'0'));
                sb.append(newchar);
            }
        }
        return sb.toString();
    }
    
}