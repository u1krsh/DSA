class Solution {
    public int orangesRotting(int[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;

        boolean[][] visited = new boolean[rows][cols];

        Queue<int[]> q = new LinkedList<>();

        int fresh =0;
        for(int i =0 ;i < rows;i++){
            for(int j =0;j<cols;j++){
                if(grid[i][j] == 2) q.add(new int[]{i,j,0});
                else if(grid[i][j] == 1) fresh++;
            }
        }

        int mins = 0;

        while(!q.isEmpty()){
            int[] curr = q.poll();

            int r = curr[0], c = curr[1], time = curr[2];

            if(!visited[r][c]){
                visited[r][c] = true;

                mins = Math.max(mins, time);

                if(grid[r][c] == 1) fresh--;

                if(r + 1< rows && !visited[r+1][c] && grid[r+1][c] == 1) q.add(new int[]{r+1, c, time+1});
                if(r - 1 >= 0 && !visited[r-1][c] && grid[r-1][c] == 1) q.add(new int[]{r-1, c, time+1});
                if(c + 1< cols && !visited[r][c+1] && grid[r][c+1] == 1) q.add(new int[]{r, c+1, time+1});
                if(c - 1 >= 0 && !visited[r][c-1] && grid[r][c-1] == 1) q.add(new int[]{r, c-1, time+1});
            }
        }

        return fresh==0 ? mins : -1;
    }
}