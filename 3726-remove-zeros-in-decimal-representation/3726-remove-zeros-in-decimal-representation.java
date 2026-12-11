class Solution {
    public long removeZeros(long n) {
        String s = Long.toString(n);
        s = s.replace("0", "");
        long num = Long.valueOf(s);
        return num;
    }
}