class Solution {
    public int[] productExceptSelf(int[] nums) {
        int[] fwd = new int[nums.length];
        int[] bck = new int[nums.length];
        int[] res = new int[nums.length];
        
        fwd[0] = 1;
        bck[nums.length-1] = 1;

        for(int i = 1; i<nums.length; i++){
            fwd[i] = fwd[i-1] * nums[i-1];
        }

        for(int i = nums.length-2; i>=0; i--){
            bck[i] = bck[i+1] * nums[i+1];
        }
        
        for(int i = 0;i<nums.length; i++){
            res[i] = fwd[i] * bck[i];
        }

        return res;
    }
}  
