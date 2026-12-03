class Solution {
    public boolean checkDivisibility(int n) {
        int sum = 0;
        int mul = 1;
        int original = n;
        while(n > 0){
            int rem = n % 10;
            sum += rem;
            mul *= rem;
            n = n / 10;
        }
        int total = sum + mul;
        return original % total == 0 ;
    }
}