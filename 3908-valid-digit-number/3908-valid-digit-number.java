class Solution {
    public boolean validDigit(int n, int x) {
        String num = Integer.toString(n);
        String an = Integer.toString(x);
        if(num.charAt(0) == an.charAt(0)){
            return false;
        }
        for(int i = 1; i < num.length(); i++){
            if(num.charAt(i) == an.charAt(0)){
                return true;
            }
        }
        return false;
    }
}