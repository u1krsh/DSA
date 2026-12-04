class Solution {
    public boolean checkSubarraySum(int[] nums, int k) {
        int n = nums.length;

        int[] psa = new int[n];
        psa[0] = nums[0];
        for(int i = 1;i<n;i++){
            psa[i] = psa[i-1] + nums[i];
        }

        Set<Integer> seen = new HashSet<>();

        for(int i = 1; i< n; i++){
            if(psa[i] % k == 0) return true;

            if(i >= 2) seen.add(psa[i-2] % k);

            if(seen.contains(psa[i] % k)) return true;

        }
        return false;
    }
}