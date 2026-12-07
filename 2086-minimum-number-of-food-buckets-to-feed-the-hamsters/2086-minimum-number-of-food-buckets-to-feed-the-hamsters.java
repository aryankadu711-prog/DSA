class Solution {
    public int minimumBuckets(String hamsters) {
        StringBuilder sb = new StringBuilder(hamsters);
        int count=0;
        for(int i=0;i<hamsters.length();i++){
            if(sb.charAt(i)=='H'){
                if((i-1)>=0 && sb.charAt(i-1)=='F' ){
                    continue;
                }
                else{
                    count++;
                    if((i+1)<sb.length() && sb.charAt(i+1)=='.' ){
                        sb.setCharAt(i+1, 'F'); ;
                    }
                    else if((i-1)>=0 && sb.charAt(i-1)=='.' ){
                        continue;
                    }
                    else{
                        return -1;
                    }
                }
                
            }
        }
        return count;
    }
}