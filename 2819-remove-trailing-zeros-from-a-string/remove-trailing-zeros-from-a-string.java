class Solution {
    public String removeTrailingZeros(String num) {

        StringBuilder sb = new StringBuilder();
        boolean nonzero = false;

        for(int i = num.length()-1 ;i>=0 ;i--){
            if(num.charAt(i) != '0'){
                nonzero = true;
            }
            if( !nonzero && num.charAt(i) == '0'){

                continue;
            }
            sb.append(num.charAt(i));
        }
        
        return sb.reverse().toString();
    }
}