class Solution {
    public int orangesRotting(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;

        boolean[][] visited = new boolean[n][m];

        Queue<int[]> q = new LinkedList<>();

        int fresh = 0;
        for(int i = 0; i<n;i++){
            for(int j = 0; j<m;j++){
                if(grid[i][j] == 2) q.add(new int[]{i,j,0});
                else if(grid[i][j] == 1) fresh++;
            }
        }

            int mins = 0;

        while(!q.isEmpty()){
            int[] curr = q.poll();
            int a = curr[0], b = curr[1], time = curr[2];

            if(!visited[a][b]){
                visited[a][b] = true;
                mins = Math.max(time, mins);
                if(grid[a][b] == 1) fresh--;

                if(a + 1 < n && !visited[a+1][b] && grid[a+1][b] == 1) q.add(new int[]{a+1, b, time+1});
                if(a - 1 >= 0 && !visited[a-1][b] && grid[a-1][b] == 1) q.add(new int[]{a-1, b, time+1});
                if(b + 1 < m && !visited[a][b+1] && grid[a][b+1] == 1) q.add(new int[]{a, b+1, time+1});
                if(b - 1  >= 0 && !visited[a][b-1] && grid[a][b-1] == 1) q.add(new int[]{a, b-1, time+1});
                

            }
        }

        return fresh == 0 ? mins : -1;
    }
}