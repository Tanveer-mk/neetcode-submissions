class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer, Integer> count = new HashMap<Integer, Integer>();
        for(int i = 0; i < nums.length; i++){
            count.put(nums[i], count.getOrDefault(nums[i], 0) + 1); 
        }
        PriorityQueue<int[]> heap = new PriorityQueue<>((a,b) -> a[0]- b[0]);
        for(int key : count.keySet()){
            heap.offer(new int[] {count.get(key), key});
            if(heap.size() > k) heap.poll();
        }
        int[] res = new int[k];
        for(int i = 0; i<k; i++){
            res[i] = heap.poll()[1];
        }
        return res;
    }
}
