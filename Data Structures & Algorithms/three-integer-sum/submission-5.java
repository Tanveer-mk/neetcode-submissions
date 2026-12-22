class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> res = new ArrayList<>();
        for(int i = 0; i<nums.length-2; i++){
            if(i > 0 && nums[i] == nums[i-1]) continue;
            int l = i + 1;
            int r = nums.length-1;
            while(l < r){
                if( l - 1 != i && nums[l] == nums[l - 1]){
                    l++; continue;
                }
                if( r + 1 != nums.length && nums[r] == nums[r + 1] ){
                    r--; continue;
                }
            
                int total = nums[i] + nums[l] + nums[r];
                if(total > 0) r--;
                else if(total < 0) l++;
                else {
                    res.add(Arrays.asList(nums[i], nums[l], nums[r]));
                    l++;
                    r--;
                }
            }
        }

        return res;
    }
}
