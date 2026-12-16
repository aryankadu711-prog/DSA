class Solution {
    public List<String> letterCombinations(String digits) {
        if(digits.length() == 0)
            return new ArrayList<>();
        String arr[]={"abc","def","ghi","jkl","mno","pqrs","tuv","wxyz"};
        StringBuilder temp= new StringBuilder();
        List<String> l= new ArrayList<>();
        solve(digits,0,temp,l,arr);
        return l;
    }
    public void solve(String digits, int idx, StringBuilder temp,List<String> l,String arr[]){
        if(idx>=digits.length()){
            l.add(temp.toString());
            return;
        }
        char ch=digits.charAt(idx);
        String str=arr[(ch-'0')-2];
        for(int i=0;i<str.length();i++){
            temp.append(str.charAt(i));
            solve(digits,idx+1,temp,l,arr);
            temp.deleteCharAt(temp.length() - 1);
        }
    }
}