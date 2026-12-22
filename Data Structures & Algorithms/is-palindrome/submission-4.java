class Solution {
    public boolean isPalindrome(String s) {
        s = s.toLowerCase();
        for(char c : s.toCharArray()){
            if(!(c >= 'a' && c <= 'z') && !(c >= '0' && c <= '9')){
                s = s.replace(String.valueOf(c), "");
            }
        }
        
        char[] arr = s.toCharArray();

        for(int i = 0; i<arr.length/2; i++){
            if(!(arr[i] == arr[arr.length-i-1])) return false; 
        }

        return true;
    }
}
