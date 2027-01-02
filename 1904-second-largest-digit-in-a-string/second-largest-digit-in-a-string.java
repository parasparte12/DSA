class Solution {
    public int secondHighest(String s) {
        int l=-1,sm=-1;
        for(char c:s.toCharArray()){
            if(Character.isDigit(c)){
                int d=c-'0';
                if(d>l){
                    sm=l;
                    l=d;
                }else if(d>sm && d<l){
                    sm=d;
                }
            }
        }
        return sm;
        
    }
}