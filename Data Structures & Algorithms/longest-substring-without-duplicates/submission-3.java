class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashSet<Character> unique = new HashSet<>();
        int l = 0;
        int r;
        int max = 0;

        for(r = 0; r<s.length(); r++){
            unique.add(s.charAt(r));
            while(unique.size() < r-l+1){
                if(s.charAt(l) != s.charAt(r)) unique.remove(s.charAt(l));
                l++;
            }
            max = r-l+1 > max ? r-l+1 : max;
        }
         
        return max;
    }
}
