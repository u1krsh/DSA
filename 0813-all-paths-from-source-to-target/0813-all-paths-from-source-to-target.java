class Solution {
    public List<List<Integer>> allPathsSourceTarget(int[][] graph) {
        List<List<Integer>> res = new ArrayList<>();
        boolean[] visited = new boolean[graph.length];
        List<Integer> path = new ArrayList<>();
        path.add(0);
        modBfs(graph, res, visited, path, 0, graph.length - 1);
        return res;

    }

    private void modBfs(int[][] graph, List<List<Integer>> res, boolean[] visited, List<Integer> path, int curr, int target){
        if(curr == target){
            res.add(new ArrayList<>(path));
        }

        for(int i =0; i< graph[curr].length;i++){
            int dest = graph[curr][i];
            if(!visited[dest]){
                visited[curr] = true;
                path.add(dest);
                modBfs(graph, res, visited, path, dest, target);
                path.remove(path.size() - 1);
                visited[curr] = false;
            }
        }
    }
}