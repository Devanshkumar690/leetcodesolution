class Solution {
    public String maximumOddBinaryNumber(String s) {

        int one  = 0;
        int zero = 0;
        for(int i = 0 ; i< s.length();i++){
            if(s.charAt(i) == '1')
                one++;
            else
                zero++;
        }

        StringBuilder sb = new StringBuilder();


        for(int i = 0 ; i< s.length()-1;i++){
            if(one > 1){
                sb.append('1');
                one--;
            }
            else{
                sb.append('0');
            }            
        }
        sb.append('1');

        return sb.toString();
    }
}