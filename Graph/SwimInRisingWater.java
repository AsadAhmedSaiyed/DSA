public class SwimInRisingWater{
    //minimise the max or maximise the min -> BS on the ans
    int dirs[][] = {{1,0}, {0,1}, {-1,0}, {0,-1}};
    private boolean possible(int i, int j, int grid[][], boolean vis[][], int t){
        if(i < 0 || j < 0 || i >= grid.length || j >= grid[0].length || vis[i][j] == true || grid[i][j] > t){
            return false;
        }

        vis[i][j] = true;
        if(i == (grid.length-1) && j == (grid[0].length-1)){
            return true;
        }
        for(int dir[] : dirs){
            int x = i + dir[0];
            int y = j + dir[1];
            if(possible(x, y, grid, vis, t)){
                return true;
            }
        }
        return false;
    }
    public int swimInWater(int[][] grid) {
        int n = grid.length;
        int l = 0;
        int h = n*n-1;
        int ans = 0;
        while(l<=h){
            int mid = (l+h)/2;
            boolean vis[][] = new boolean[n][n];
            if(possible(0, 0, grid, vis, mid)){
               ans = mid;
               h = mid-1;
            }else{
                l = mid+1;
            }
        }
        return ans;
    }
}