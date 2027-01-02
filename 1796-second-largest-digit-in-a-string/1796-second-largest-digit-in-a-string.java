class Solution {
    public int secondHighest(String s) {
        int m1 = -1;
        int m2 = -1;

        for(int i = 0; i < s.length(); i++){
            char ch = s.charAt(i);
            if(Character.isDigit(ch)){
                int num = ch - '0';
                if(m1 < num){
                    m2 = m1;
                    m1 = num;
                }
                else if(num > m2 && num < m1){
                    m2 = num;
                }
            }
        }
        
        return m2;
    }
}