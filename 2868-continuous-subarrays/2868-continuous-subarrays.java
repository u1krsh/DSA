class Solution {
    public long continuousSubarrays(int[] nums) {
        Deque<Integer> minQ = new ArrayDeque<>();
        Deque<Integer> maxQ = new ArrayDeque<>();
        long nuSu = 0;
        int left =0;
        int n = nums.length;
        for(int right = 0; right< n;right++){
            int x = nums[right];


            while(!maxQ.isEmpty() && maxQ.peekLast() < x) maxQ.pollLast();
            while(!minQ.isEmpty() && minQ.peekLast() > x) minQ.pollLast();

            maxQ.addLast(x);
            minQ.addLast(x);


            while(maxQ.peekFirst() - minQ.peekFirst() > 2){
                if(maxQ.peekFirst() == nums[left]) maxQ.pollFirst();
                if(minQ.peekFirst() == nums[left]) minQ.pollFirst();
                left++;
            }
            nuSu += right-left +1;
        }
        return nuSu;
    }
}
