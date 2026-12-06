class Solution {
    public boolean canAliceWin(int[] nums) {
        int sum = 0;
        int bSum = 0;
        for(int num : nums){
            if(num < 10){
                sum += num;
            }
            else{
                bSum += num;
            }
        }
        if(sum == bSum){
            return false;
        }
        return true;
    }
}