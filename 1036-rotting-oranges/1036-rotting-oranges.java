class Solution {
    public int orangesRotting(int[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;
        Queue<int[]> q = new LinkedList<>();

        boolean[][] visited = new boolean[rows][cols];

        int fresh = 0;

        for(int r = 0; r< rows;r++){
            for(int c = 0;c<cols;c++){
                if(grid[r][c] == 2) q.add(new int[]{r,c,0});
                else if(grid[r][c] == 1 ) fresh++;
            }
        }

        int mins = 0;

        while(!q.isEmpty()){
            int[] curr = q.poll();
            int r = curr[0], c = curr[1], time = curr[2];

            if(!visited[r][c]){
                visited[r][c] = true;
                if(grid[r][c] == 1) fresh--;
                mins = Math.max(mins, time);
               

                if(r + 1 < rows && grid[r+1][c] == 1 && !visited[r+1][c]) q.add(new int[]{r+1, c, time+1});
                if(r-1 >= 0 && grid[r-1][c] == 1 && !visited[r-1][c]) q.add(new int[]{r-1, c, time+1});
                if(c + 1 < cols && grid[r][c+1] == 1 && !visited[r][c+1]) q.add(new int[]{r, c + 1, time+1});
                if(c -1 >= 0 && grid[r][c-1] == 1 && !visited[r][c-1]) q.add(new int[]{r, c-1, time+1});
            }
        }
        return fresh == 0 ? mins : -1;
     }
}