class Solution {
    public int orangesRotting(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int fresh = 0;
        int time = 0;
        Queue<int[]> q = new LinkedList<>();
        for(int i=0; i<m; i++){
            for(int j=0; j<n; j++){
                if(grid[i][j] == 1){
                    fresh++;
                }
                if(grid[i][j] == 2){
                    q.add(new int[]{i,j});
                }
            }
        }
        while(!q.isEmpty() && fresh != 0){
            int currRot = q.size();
            while(currRot > 0){
                int[] node = q.poll();
                int x = node[0];
                int y = node[1];
                // for X,Y check left, right, up, down
                //left
                if(y-1>=0 && grid[x][y-1]==1){
                    grid[x][y-1] = 2;
                    q.add(new int[]{x,y-1});
                    fresh--;
                }
                //right
                if(y+1<n && grid[x][y+1]==1){
                    grid[x][y+1] = 2;
                    q.add(new int[]{x,y+1});
                    fresh--;
                }
                //up
                if(x-1>=0 && grid[x-1][y]==1){
                    grid[x-1][y] = 2;
                    q.add(new int[]{x-1,y});
                    fresh--;
                }
                // down
                if(x+1<m && grid[x+1][y]==1){
                    grid[x+1][y] = 2;
                    q.add(new int[]{x+1,y});
                    fresh--;
                }
                currRot--;
            }
            time++;
        }
        if(fresh == 0) return time;
        else {
            return -1;
        }
    }
}