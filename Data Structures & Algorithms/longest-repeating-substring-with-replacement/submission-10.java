class Solution {
    public int characterReplacement(String s, int k) {
        int maxCount = 0;
        int maxFreq = 0;
        char[] arr = s.toCharArray();
        int[] freq = new int[26];
        int l = 0;

        for(int r = 0; r < arr.length; r++){
            freq[arr[r] - 'A']++;
            maxFreq = Math.max(maxFreq, freq[arr[r] - 'A']);

            while((r - l + 1) - maxFreq > k){
                freq[arr[l] - 'A']--;
                l++;
            }

            maxCount = Math.max(r - l + 1, maxCount);
        }

        return maxCount;
    }
}