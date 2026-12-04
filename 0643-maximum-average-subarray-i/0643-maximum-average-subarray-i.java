class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int n = nums.length;
        int[] psa = new int[n];
        psa[0] = nums[0];
        for(int i =1;i<n;i++){
            psa[i] = psa[i-1] + nums[i];
        }
        if(n == 1) return nums[0];

        int max = psa[k-1];

        for(int i = k;i<n;i++){
            max = Math.max(max, psa[i] - psa[i-k]);
        }
        return max / (double) k;
    }
}