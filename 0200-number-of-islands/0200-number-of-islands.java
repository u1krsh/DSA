class Solution {

    private void dfs(int i, int j, char[][] grid, boolean[][] visited, int rows, int cols){
        if(i <0 || j <0 || i >= rows || j >= cols || visited[i][j] || grid[i][j] != '1'){
            return;
        }
        visited[i][j] = true;
        dfs(i+1, j, grid, visited, rows, cols);
        dfs(i, j+1, grid, visited, rows, cols);
        dfs(i-1, j, grid, visited, rows, cols);
        dfs(i, j-1, grid, visited, rows, cols);
    }
    public int numIslands(char[][] grid) {
        int rows= grid.length;
        int cols = grid[0].length;

        boolean[][] visited = new boolean[rows][cols];
        int numsIs = 0;

        for(int i =0 ;i<rows;i++){
            for(int j =0;j<cols;j++){
                if(!visited[i][j] && grid[i][j] == '1'){
                    dfs(i, j , grid, visited, rows, cols);
                    numsIs++;
                }
            }
        }

        return numsIs;
    }
}