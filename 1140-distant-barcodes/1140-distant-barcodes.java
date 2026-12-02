class Solution {
    public int[] rearrangeBarcodes(int[] barcodes) {
        int n = barcodes.length;
        Map<Integer, Integer> freq = new HashMap<>();

        for(int x : barcodes) freq.merge(x, 1, Integer::sum);


        PriorityQueue<int[]> hep = new PriorityQueue<>((a,b) -> b[1]-a[1]);

        for(Map.Entry<Integer, Integer> e : freq.entrySet()){
            hep.add(new int[]{e.getKey(), e.getValue()});
        }


        

        int[] res = new int[n];
        int[] prev = null;

        for(int i =0;i<n;i++){
            int[] temp = hep.poll();
            res[i] = temp[0];
            temp[1]--;

            if(prev != null && prev[1] > 0) hep.add(prev);
            prev = temp;
        }
        return res;


    }
}