class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer, Integer> count = new HashMap<Integer, Integer>();
        List<Integer>[] buckets = new List[nums.length+1];
        
        for(int i = 0; i<=nums.length; i++){
            buckets[i] = new ArrayList<>();
        }

        for(int i = 0; i < nums.length; i++){
            count.put(nums[i], count.getOrDefault(nums[i], 0) + 1); 
        }

        for(Map.Entry<Integer, Integer> entry : count.entrySet()){
            buckets[entry.getValue()].add(entry.getKey());
        }

        int[] res = new int[k];
        int r = 0;
        for(int i = buckets.length - 1; i > 0 && r < k; i--){
            for(int j : buckets[i]){
                res[r++] = j;
                if(r == k) return res;
            }
            
        }
        return res;
    }
}
