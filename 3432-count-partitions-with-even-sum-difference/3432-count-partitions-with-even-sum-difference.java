class Solution {
    public int countPartitions(int[] nums) {
        int count = 0;
        int lSum = 0;
        for(int i = 0; i < nums.length -1 ; i++){
            lSum += nums[i];
            int rSum = 0;
            for(int j = i+1 ; j < nums.length; j++){
                rSum += nums[j];
            }
            int ans = lSum - rSum;
            if(ans % 2 == 0){
                count++;
            }
        }
        return count;
    }
}