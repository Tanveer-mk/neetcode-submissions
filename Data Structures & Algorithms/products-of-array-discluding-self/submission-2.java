class Solution {
    public int[] productExceptSelf(int[] nums) {
        int[] products = new int[nums.length];
        int[] productsRev = new int[nums.length];
        products[0] = nums[0];
        for (int i = 1; i < nums.length; i++) {
            products[i] = products[i - 1] * nums[i];
        }
        productsRev[nums.length - 1] = nums[nums.length - 1];
        for (int i = nums.length - 2; i >= 0; i--) {
            productsRev[i] = productsRev[i + 1] * nums[i];
        }

        int[] res = new int[nums.length];
        for (int i = 0; i < nums.length; i++) {
            if (i == 0)
                res[i] = productsRev[i + 1];
            else if (i == nums.length - 1)
                res[i] = products[i - 1];
            else
                res[i] = products[i - 1] * productsRev[i + 1];
        }

        return res;
    }
}
