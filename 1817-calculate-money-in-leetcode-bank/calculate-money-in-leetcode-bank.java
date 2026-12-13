class Solution {
    public int totalMoney(int n) {

        int sum = 0;
        int value = 1;
        for( int i = 0 ; i<n ; i++ ){
            

            if(i%7 == 0 && i!=0){
                value = value-6;
            }

            sum +=value;

            

            value++;


           
        }

        return sum;
    }
}