class Solution {
    public int numberOfBoomerangs(int[][] points) {
        int total =0;
        for(int[] x : points){
            HashMap<Integer, Integer> pnt = new HashMap<>();

            for(int[] y : points){
                int dx = x[0] - y[0];
                int dy = x[1] - y[1];
                int eu = dx*dx + dy*dy;

                int c = pnt.getOrDefault(eu,0);
                total += 2 * c;
                pnt.put(eu, c+1);
            }
            
        }
        return total;
    }
}