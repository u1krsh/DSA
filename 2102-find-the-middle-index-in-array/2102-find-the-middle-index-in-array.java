class Solution {
    public int findMiddleIndex(int[] nums) {
        int n = nums.length;
        int[] psa = new int[n];
        psa[0] = nums[0];
        int[] ssa = new int[n];
        ssa[n-1] = nums[n-1];

        for(int i =1;i<n;i++){
            psa[i] = psa[i-1] + nums[i];
        }

        for(int i = n-2; i>=0;i--){
            ssa[i] = ssa[i+1] + nums[i];
        }

        for(int i =0; i<n;i++){
            if(psa[i] == ssa[i]) return i;
        }
        return -1;

    }
}