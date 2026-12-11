class Solution {
    public boolean fun(char c){
        return "aeiouAEIOU".indexOf(c) != -1;
    }
    public boolean halvesAreAlike(String s) {
        int l = s.length();
        int count = 0;
        for(int i = 0 ; i<l/2;i++){
            
            if(fun(s.charAt(i))){
                count++;
            }
            
            
            if(fun(s.charAt(i+l/2))){
                    count--;
            }
            
        }
        return count == 0;
    }
}