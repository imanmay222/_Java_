class Solution {
    //2 phase logic to be used : 

    //count the no. of 0's (land) connected components which are not connected with the boundary 0.
    // 1. first convert all the boundary 0's to 1. 
    // 2. then count the connected component for 0. and return the count(Answer). 
    public void dfsBoundary(int grid[][],boolean vis[][],int row,int col){
        //base case
        if(row<0 || row>=grid.length || col<0 || col>=grid[0].length || vis[row][col] || grid[row][col]==1){
            return;
        }

        vis[row][col]=true;
        grid[row][col]=1;
        //traverse all the direction
        int dir[][]={{-1,0},{0,-1},{1,0},{0,1}}; //directions
        for(int i=0;i<dir.length;i++){
            int neighR=dir[i][0];
            int neighC=dir[i][1];

            dfsBoundary(grid,vis,row+neighR,col+neighC);
        }
    }

    public int dfs(int grid[][]){
        boolean vis[][]=new boolean[grid.length][grid[0].length];
        int ct=0;

        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[0].length;j++){
                if(!vis[i][j] && grid[i][j]==0){
                    ct++;
                    dfsUtil(grid,vis,i,j);
                }
            }
        }return ct;
    }

    public void dfsUtil(int grid[][],boolean vis[][],int row,int col){
        //base case
         if(row<0 || row>=grid.length || col<0 || col>=grid[0].length || vis[row][col] || grid[row][col]==1){
            return;
        }

        vis[row][col]=true;
        //traverse all the direction
        int dir[][]={{-1,0},{0,-1},{1,0},{0,1}}; //directions
        for(int i=0;i<dir.length;i++){
            int neighR=dir[i][0];
            int neighC=dir[i][1];

            dfsUtil(grid,vis,row+neighR,col+neighC);
        }
    }


    public int closedIsland(int[][] grid) {
        boolean vis[][]=new boolean[grid.length][grid[0].length];

        //traverse the dfs for all the boundaries in the for loop.

        int m=grid.length;
        int n=grid[0].length;


        for(int i=0;i<m;i++){
            dfsBoundary(grid,vis,i,0);
            dfsBoundary(grid,vis,i,n-1); 
        }

        for(int j=0;j<n;j++){
            dfsBoundary(grid,vis,0,j); 
            dfsBoundary(grid,vis,m-1,j); 
        }

        //now use the count the connected components to get answer.

        return dfs(grid);

    }
}