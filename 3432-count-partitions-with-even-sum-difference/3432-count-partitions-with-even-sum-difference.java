class Solution {
    public int countPartitions(int[] nums) {
        int count = 0;
        int lSum = 0;
        for(int i = 0; i < nums.length; i++){
            lSum += nums[i];
        }
        int rSum = 0;
        for(int i = 0; i < nums.length-1; i++){
            rSum += nums[i];
            lSum -= nums[i];
            if(Math.abs(rSum - lSum) % 2 == 0){
                count++;
            }
        }
        return count;
    }
}