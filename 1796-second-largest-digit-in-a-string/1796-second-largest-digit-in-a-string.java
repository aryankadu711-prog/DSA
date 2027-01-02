class Solution {
    public int secondHighest(String s) {
        int n=s.length();
        int max=-1;
        int max1=-1;
        for(int i=0;i<n;i++){
            char ch=s.charAt(i);
            if(Character.isDigit(ch)){
                int num = ch - '0';
                if(num>max){
                    max1=max;
                    max=num;
                }
                else if(num==max)continue;
                else if(num>max1){
                    max1=num;
                }
            }
        }
        return max1;

    }
}