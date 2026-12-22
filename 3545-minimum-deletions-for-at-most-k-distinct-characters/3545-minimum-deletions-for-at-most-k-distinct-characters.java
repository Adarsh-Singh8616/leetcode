class Solution {
    public int minDeletion(String s, int k) {
        int[] arr = new int[26];
        int count = 0;
        for(int i = 0; i < s.length(); i++){
            char ch = s.charAt(i);
            arr[ch - 'a']++;
        }
        Arrays.sort(arr);
        for(int i = 0; i < arr.length; i++){
            if(arr[i] != 0){
                count++;
            }
        }
        if(count <= k){
            return 0;
        }
        int sum = 0;
        int i = 0;
        while(count > k){
            sum += arr[26 - count];
            count--;
        }
        return sum;
    }
}