class Solution {
    public int[] countPoints(int[][] points, int[][] queries) {
        int[] ans = new int[queries.length];

        for (int i = 0; i < queries.length; i++) {
            int x1 = queries[i][0];
            int y1 = queries[i][1];
            int r = queries[i][2];

            for (int[] y : points) {
                int x2 = y[0];
                int y2 = y[1];
                int dx = x1 - x2;
                int dy = y1 - y2;
                if (dx * dx + dy * dy <= r * r) ans[i]++;
            }
        }
        return ans;
    }
}