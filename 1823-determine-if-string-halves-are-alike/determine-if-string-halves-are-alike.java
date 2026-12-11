class Solution {
    public boolean fun(char c){
        return "aeiouAEIOU".indexOf(c) != -1;
    }
    public boolean halvesAreAlike(String s) {
        int l = s.length();
        int count = 0;
        for(int i = 0 ; i<l;i++){
            if(i < l/2){
                if(fun(s.charAt(i))){
                    count++;
                }
            }
            else{
                if(fun(s.charAt(i))){
                    count--;
                }
            }
        }
        return count == 0;
    }
}