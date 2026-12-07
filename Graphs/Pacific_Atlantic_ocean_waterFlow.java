class Solution {
    
    public void dfs(int heights[][],boolean vis[][],int row,int col){
        //base case.
        if(row<0 || row>=heights.length || col<0 || col>=heights[0].length || vis[row][col]){
            return;
        }

        vis[row][col]=true;

        int dir[][]={{0,-1},{-1,0},{1,0},{0,1}};
        for(int i=0;i<dir.length;i++){
            int neighR=dir[i][0];
            int neighC=dir[i][1];
            
            //check the reverse condition flowing from inward to outside. (just reverse the direction)
            // as we are traversing from the boundary of each of pacific and atlantic boundary.
            if(row+neighR>=0 && row+neighR<vis.length && col+neighC>=0 && col+neighC<vis[0].length && heights[row][col]<=heights[row+neighR][col+neighC]){
                dfs(heights,vis,row+neighR,col+neighC);
            }
        }
    }
    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        int m=heights.length;
        int n=heights[0].length;

        boolean p_vis[][]=new boolean[m][n];
        boolean a_vis[][]=new boolean[m][n];

        for(int i=0;i<m;i++){
            dfs(heights,p_vis,i,0);
            dfs(heights,a_vis,i,n-1);
        }
        for(int j=0;j<n;j++){
            dfs(heights,p_vis,0,j);
            dfs(heights,a_vis,m-1,j);
        }

        List<List<Integer>> ans=new ArrayList<>();
         
        //traverse both the visited array.
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(p_vis[i][j] && a_vis[i][j]){
                    List<Integer> list=new ArrayList<>();
                    list.add(i);
                    list.add(j);
                    ans.add(list);
                }
            }
        } return ans;
    }
}