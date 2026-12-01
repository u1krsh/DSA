class Solution {
    public int longestSubarray(int[] nums, int limit) {
        Deque<Integer> minQ = new ArrayDeque<>();
        Deque<Integer> maxQ = new ArrayDeque<>();
        int left = 0, best =0;


        for(int right = 0;right < nums.length;right++){
            int x = nums[right];

            while(!minQ.isEmpty() && minQ.peekLast() > x) minQ.pollLast();
            while(!maxQ.isEmpty() && maxQ.peekLast() < x) maxQ.pollLast();
            minQ.addLast(x);
            maxQ.addLast(x);

            while(maxQ.peekFirst() - minQ.peekFirst() > limit){
                if(minQ.peekFirst() == nums[left]) minQ.pollFirst();
                if(maxQ.peekFirst() == nums[left]) maxQ.pollFirst();
                left++;
            }
            best  = Math.max(best, right - left +1 );
        }
        return best;
    }
}