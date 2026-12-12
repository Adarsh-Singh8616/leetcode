class Solution {
    public long maxProduct(int[] nums) {
        long m1 = 0;
        long m2 = 0;
        for(int num : nums){
            long val = Math.abs((long)num);
            if(val > m1){
                m2 = m1;
                m1 = val;
            }
            else if(val > m2){
                m2 = val;
            }
        }
        long ans = m1 * m2;
        return ans * 100000;
    }
}