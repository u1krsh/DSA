class Solution {
    public int findCenter(int[][] edges) {
        int n = edges.length + 1;          
        int[] freq = new int[n + 1];       

        for (int[] e : edges) {
            freq[e[0]]++;
            freq[e[1]]++;
        }

        for (int i = 1; i <= n; i++) {
            if (freq[i] != 1) return i;
        }
        return -1;
    }
}