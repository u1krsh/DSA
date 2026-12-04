class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer, Integer> hm = new HashMap<>();
        for(int x : nums) hm.merge(x, 1, Integer::sum);

        PriorityQueue<int[]> heap = new PriorityQueue<>((a,b) -> b[1]-a[1]);

        for(Map.Entry<Integer, Integer> e : hm.entrySet()){
            heap.add(new int[]{e.getKey(), e.getValue()});
        }
        int[] nig = new int[k];
        int count = 0;
        while(count < k){
            nig[count] = heap.poll()[0];
            count++;
        }

        return nig;

    }
}