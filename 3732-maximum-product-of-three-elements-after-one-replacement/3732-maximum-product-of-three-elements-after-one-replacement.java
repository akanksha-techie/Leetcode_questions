class Solution {
    public long maxProduct(int[] nums) {
        Arrays.sort(nums);
        int n = nums.length;
        long a = nums[0];
        long b = nums[1];
        long c = nums[n - 2];
        long d = nums[n - 1];
        long x = 100000;
        long a1 = a * b * x;
        long a2 = c * d * x;
        long a3 = -a * d * x;
        return Math.max(a1, Math.max(a2, a3));
    }
}