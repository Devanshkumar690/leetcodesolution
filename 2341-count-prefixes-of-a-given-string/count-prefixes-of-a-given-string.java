class Solution {

    public boolean fun(String str,String s){
        for(int i =0 ;i<str.length();i++) {
            if(str.charAt(i) != s.charAt(i)){
                return false;
            }
            
        }
        return true;   
    }   

    public int countPrefixes(String[] words, String s) {
        
        int l = s.length();
        int count = 0;
        for(String str : words){
            if(str.length()>l){
                continue;
            }
            if(fun(str,s) == true){
                count++;
            }
        }
        return count;
    }
}