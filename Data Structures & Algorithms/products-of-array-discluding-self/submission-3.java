class Solution {
    public int[] productExceptSelf(int[] nums) {
        int[] fwd = new int[nums.length];
        fwd[0] = nums[0];
        
        int[] bck = new int[nums.length];
        bck[nums.length-1] = nums[nums.length-1];

        for(int i = 1; i<nums.length; i++){
            fwd[i] = fwd[i-1] * nums[i];
        }

        for(int i = nums.length-2; i>=0; i--){
            bck[i] = bck[i+1] * nums[i];
        }

        int[] res = new int[nums.length];
        res[0] = bck[1];
        res[nums.length-1] = fwd[nums.length-2];
        
        for(int i = 1;i<nums.length-1; i++){
            res[i] = fwd[i-1] * bck[i+1];
        }


        return res;
    }
}  
