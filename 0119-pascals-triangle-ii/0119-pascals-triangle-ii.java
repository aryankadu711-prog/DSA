class Solution {
    public List<Integer> getRow(int rowIndex) {
        List<List<Integer>> list = new ArrayList<>();
        // if (rowIndex==0){
        //     list.add(new ArrayList<>());
        //     list.get(0).add(1);
        //     return list.get(0);
        // }
        for(int i=0;i<=rowIndex;i++){
            list.add(new ArrayList<>());
            for(int j=0;j<=i;j++){
                if(j==0||j==i){
                    list.get(i).add(1);
                }
                else{
                    int sum=list.get(i-1).get(j-1)+list.get(i-1).get(j);
                    list.get(i).add(sum);
                }
            }
        }
        return list.get(rowIndex);
    }
}