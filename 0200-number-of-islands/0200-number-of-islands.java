class Solution {
    public int numIslands(char[][] grid) {
        if(grid == null  || grid.length == 0 || grid.length == 0){
            return 0;
        }
        int numRow = grid.length;
        int numCol = grid[0].length;
        int[][] dirs = {{1,0}, {-1,0}, {0,1}, {0, -1}};

        boolean[][] visited = new boolean[numRow][numCol];
        int count = 0;
        for(int r = 0; r< numRow;r++){
            for(int c=0; c<numCol;c++){
                if(!visited[r][c] && grid[r][c] == '1'){
                    bfs(r,c, visited, grid, dirs);
                    count++;
                }
            }
        }
        return count;
    }

    private void bfs(int row, int col, boolean[][] visited, char[][] grid, int[][] dir){
        int numRow = grid.length;
        int numCol = grid[0].length;

        Queue<int[]> queue = new LinkedList<>();
        queue.offer(new int[]{row, col});
        visited[row][col] = true;
        while(!queue.isEmpty()){
            int[] cell = queue.poll();
            int r = cell[0];
            int c = cell[1];

            for(int[] d: dir){
                int nr = r +d[0];
                int nc = c + d[1];
                if(nr < 0 || nc < 0 || nr >=numRow || nc >=numCol){
                    continue;
                }
                if(visited[nr][nc]){
                    continue;
                }
                if(grid[nr][nc] == '0'){
                    continue;
                }
                visited[nr][nc] = true;
                queue.offer(new int[]{nr,nc});
            }
        }
    }
}