class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < numCourses; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] p : prerequisites) {
            adj.get(p[1]).add(p[0]);   
        }

        int[] state = new int[numCourses];
        for (int i = 0; i < numCourses; i++) {
            if (hasCycle(i, adj, state)) return false;
        }
        return true;
    }

    private boolean hasCycle(int u, List<List<Integer>> adj, int[] state) {
        if (state[u] == 1) return true;    
        if (state[u] == 2) return false;   

        state[u] = 1;
        for (int v : adj.get(u)) {
            if (hasCycle(v, adj, state)) return true;
        }
        state[u] = 2;
        return false;
    }
}