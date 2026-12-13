class Solution {
    public String replaceDigits(String s) {
        char[] arr = s.toCharArray(); 
        for(int i = 0; i < arr.length; i++){
            char ch = arr[i];
            if(Character.isDigit(ch)){
                arr[i] = (char)(arr[i-1] + (ch - '0'));
            }
        }
        return new String(arr);
        
    }
}