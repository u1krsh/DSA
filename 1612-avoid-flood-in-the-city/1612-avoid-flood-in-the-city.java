class Solution {
    public int[] avoidFlood(int[] rains) {
        int n = rains.length;
        int[] ans = new int[n];
        Map<Integer, Integer> full = new HashMap<>();   
        TreeSet<Integer> zeros = new TreeSet<>();      

        for (int i = 0; i < n; i++) {
            int lake = rains[i];

            if (lake == 0) {
                zeros.add(i);
                ans[i] = 1;            
            } else {
                if (full.containsKey(lake)) {
                    Integer dry = zeros.higher(full.get(lake));
                    if (dry == null) return new int[0];   
                    ans[dry] = lake;
                    zeros.remove(dry);
                }
                full.put(lake, i);
                ans[i] = -1;
            }
        }
        return ans;
    }
}