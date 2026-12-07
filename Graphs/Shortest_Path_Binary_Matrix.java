class Solution {
    class Info{
        int row,col,path;
        public Info(int row,int col,int path){
            this.row=row;
            this.col=col;
            this.path=path;
        }
    }


    // Concept is pretty simple---> 
    // Whenever you encounter with shortest path from source to distance , use BFS.
    // including neighbours, you have to include diagonals also, in direction array.
    // use the BFS, wheneever you get n-1,n-1 which is destination , return the curr.path as the ans.

    public int shortestPathBinaryMatrix(int[][] grid) {
        int n=grid.length;
        //base case
        if(grid[0][0]==1 || grid[n-1][n-1]==1){
            return -1;
        }
        

        Queue<Info> q1=new LinkedList<>();
        q1.add(new Info(0,0,1));

        int dir[][]={{-1,0},{0,-1},{1,0},{0,1},{-1,-1},{-1,1},{1,-1},{1,1}}; //all 8 directions.

        boolean vis[][]=new boolean[n][n];

        while(!q1.isEmpty()){
            Info curr=q1.remove();
            
            if(curr.row==n-1 && curr.col==n-1){
                return curr.path;
            }
            if(!vis[curr.row][curr.col]){
                vis[curr.row][curr.col]=true;
                for(int i=0;i<dir.length;i++){
                int neighRow=dir[i][0]+curr.row;
                int neighCol=dir[i][1]+curr.col;
                
                if(neighRow<0 || neighCol<0 || neighRow>=n || neighCol>=n || vis[neighRow][neighCol] || grid[neighRow][neighCol]==1){
                    continue;
                }

                q1.add(new Info(neighRow,neighCol,curr.path+1));
            }
            }
            //traverse all the 8 directions. 
            
        }return -1;
    }
}