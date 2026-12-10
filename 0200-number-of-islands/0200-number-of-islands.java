class Solution {

    private void dfs(int i, int j, char[][] grid, int rows, int  cols,boolean[][] visited){

        if(i <0 || j <0 || i>=rows || j >= cols || visited[i][j] || grid[i][j] != '1'){
            return;
        }
        visited[i][j] = true;
        dfs(i+1, j, grid, rows, cols, visited);
        dfs(i, j+1, grid, rows, cols, visited);
        dfs(i-1, j, grid, rows, cols, visited);
        dfs(i, j-1, grid, rows, cols, visited);
        
    }
    public int numIslands(char[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;
        
        boolean[][] visited = new boolean[rows][cols];
        int numIs = 0;
        for(int i = 0;i<rows;i++){
            for(int j = 0; j<cols;j++){
                if(grid[i][j] == '1' && !visited[i][j]){
                    dfs(i,j, grid, rows, cols, visited);
                    numIs = numIs +1;
                }
            }
        }

        return numIs;

    }
}