class Solution {
    public int minElement(int[] nums) {
        int m = Integer.MAX_VALUE;
        for(int n : nums){
            int sum = 0;

            while(n!=0){
                int l = n%10;
                n/=10;
                sum+=l;
            }
            m = Math.min(m,sum);

        }
        return m;

    }
}