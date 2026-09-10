class Solution {

    int[][] directions = {{-1,0},{1,0},{0,-1},{0,1}};
    public int numIslands(char[][] grid) {
        int res = 0;
        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[0].length;j++){
                if(grid[i][j]=='1'){
                    dfs(i,j,grid);
                    res++;
                }
            }
        }
        return res;
    }

    private void dfs(int x,int y,char[][] grid){
        grid[x][y] = '#';
        //System.out.println("x: "+x+" y: "+y);
        for(int[] direction: directions){
            int i = x + direction[0];
            int j = y + direction[1];
            if(i>=0 && i<grid.length && j>=0 && j<grid[0].length && grid[i][j]=='1') {
                //System.out.println("i: "+i+" j: "+j);
                dfs(i,j,grid);
            }
        }
    }
}
