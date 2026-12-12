class Solution {
    public long maxProduct(int[] nums) {
        long m1 = 0;
        long m2 = 0;
        for(int n : nums){
            long c = Math.abs((long)n);
            if(c > m1){
                m2 = m1;
                m1 = c;
            }
            else if(c > m2){
                m2 = c;
            }
            
        }
        return m1 * m2 * 100000L;
    }
}