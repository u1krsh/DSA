class Solution {
    public int shortestSubarray(int[] nums, int k) {
        int n = nums.length;

        int[] psa = new int[n+1];
        psa[0] = nums[0];
        for(int i = 0;i < n;i++){
            psa[i+1] = psa[i] + nums[i];
        }

        Deque<Integer> deq = new ArrayDeque<Integer>();
        int best = n +1;

        for(int i =0;i<=n;i++){
            while(!deq.isEmpty() && psa[i] - psa[deq.peekFirst()] >= k){
                best = Math.min(best, i- deq.pollFirst());
            }

            while(!deq.isEmpty() && psa[i] <= psa[deq.peekLast()]){
                deq.pollLast();
            }
            deq.addLast(i);
        }
        if(best == n +1 ){
            return -1;
        }
        else return best;
    }
}