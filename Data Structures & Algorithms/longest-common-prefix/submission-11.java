class Solution {
    public String longestCommonPrefix(String[] strs) {
        String check = strs[0];
        int i = 0;
        while (i < check.length()){
            for(int j = 1; j<strs.length; j++){
                if (strs[j].length() <= i || check.charAt(i) !=  strs[j].charAt(i)) return check.substring(0,i);
            }
            i++;
        }
        return check.substring(0, i);
    }
}