class Solution {
    public long maxProduct(int[] nums) {
    for (int i = 0; i < nums.length; i++) {
        nums[i] = Math.abs(nums[i]);
    }
        Arrays.sort(nums);
        
        long i = nums[nums.length-1];
        long j = nums[nums.length-2];

        return i * j * 100000;
    }
}