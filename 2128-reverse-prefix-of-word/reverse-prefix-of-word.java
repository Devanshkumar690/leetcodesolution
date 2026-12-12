class Solution {
    public String reversePrefix(String word, char ch) {
        boolean first = false;
        StringBuilder str = new StringBuilder();
        for(int  i = 0; i<word.length();i++){
            if(word.charAt(i) == ch && first == false){
                str.append(word.charAt(i));
                str.reverse();
                first = true;
            }
            else{
                str.append(word.charAt(i));
            }
            
        }
        return str.toString();
    }
}