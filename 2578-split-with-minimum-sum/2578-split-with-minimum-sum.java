class Solution {
    public int splitNum(int num) {
        String str = Integer.toString(num);
        char[] ch = str.toCharArray();
        Arrays.sort(ch);
        StringBuilder num1 = new StringBuilder();
        StringBuilder num2 = new StringBuilder();
        for(int i = 0; i < ch.length; i++){
            if(i % 2 == 0){
                num1.append(ch[i]);
            }else{
                num2.append(ch[i]);
            }
        }
        return Integer.parseInt(num1.toString()) + Integer.parseInt(num2.toString());

    }
}