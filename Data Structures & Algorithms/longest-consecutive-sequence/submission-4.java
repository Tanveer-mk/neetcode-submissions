class Solution {
    public int longestConsecutive(int[] nums) {
        HashMap<Integer, Integer> sequence = new HashMap<>();
        HashSet<Integer> check = new HashSet<>();

        for(int num : nums){
            check.add(num);
        }

        for(int num : nums){    
            if(!check.contains(num-1)) sequence.put(num, 1);
        }

        for(int key : sequence.keySet()){
            int index = key+1;
            while(check.contains(index++)){
                sequence.put(key, sequence.get(key) + 1);
            }
        }

        int max = 0;

        for(int key : sequence.keySet()){
            max = sequence.get(key) > max ? sequence.get(key) : max;
        }

        return max;
    }
}
