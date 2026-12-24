class Solution {
    public int maxScore(int[] cardPoints, int k) {
        int i=0;
        int j=0;
        int minf=0;
        int min=0;
        int len=0;
        int c=cardPoints.length-k;
        int sum=0;
        for(int l=0;l<cardPoints.length;l++){
            sum+=cardPoints[l];
        }
        if(k == cardPoints.length) return sum;
        for(int l=0;l<c;l++){
            minf+=cardPoints[l];
            j++;
        }
        min=minf;
        while(j!=cardPoints.length){
            min+=cardPoints[j];
            len=j-i+1;
            if(len>c){
                min-=cardPoints[i];
                i++;
            }
            if(min<minf){
                minf=min;
            }
            j++;
        }
        return sum-minf;
    }
}