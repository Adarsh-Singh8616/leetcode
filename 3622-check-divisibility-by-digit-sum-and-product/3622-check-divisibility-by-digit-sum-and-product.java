class Solution {
    public boolean checkDivisibility(int n) {
        int sum = 0;
        int mul = 1;
        int original = n;
        if(n < 10){
            return false;
        }
        while(n > 0){
            int rem = n % 10;
            sum += rem;
            mul *= rem;
            n = n / 10;
        }
        int total = sum + mul;
        if(total <= original){
            return original % total == 0;
        }
        return total % original == 0 ;
    }
}