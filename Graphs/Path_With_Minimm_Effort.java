class Solution {

    //Approach : for every pair of addajcnet find the MAX abs difference across the adjancent elements.
    // for all every possible path form src to dest, take the minimum.

    //Solve using the modified Dijktra's algorithm.
    class Info implements Comparable<Info>{
        int diff,row,col;
        public Info(int diff,int row,int col){
            this.diff=diff;
            this.row=row;
            this.col=col;
        }

        @Override
        public int compareTo(Info s2){
            return this.diff-s2.diff; //for ascending order of priority queue.
        }
    }

    public int minimumEffortPath(int[][] heights) {
        PriorityQueue<Info> pq=new PriorityQueue<>();
        int dist[][]=new int[heights.length][heights[0].length];
        
        //mark all the distance to infinite except src.
        for(int i=0;i<dist.length;i++){
            for(int j=0;j<dist[0].length;j++){
                dist[i][j]=Integer.MAX_VALUE;
            }
        }

        dist[0][0]=0;
        pq.add(new Info(0,0,0));

        //using bfs and dijktra's algorithm.
        while(!pq.isEmpty()){
            Info curr=pq.remove();
            int diff=curr.diff;
            int row=curr.row;
            int col=curr.col;

            //check the neighbour and calculate the max distance , and store in the pq if satifying dijktra's algorithm.
            
            int dir[][]={{-1,0},{1,0},{0,-1},{0,1}}; //up down left,right

            for(int i=0;i<dir.length;i++){
                int neighR=dir[i][0];
                int neighC=dir[i][1];

                if(row+neighR<0 || row+neighR>=dist.length || col+neighC<0 || col+neighC>=dist[0].length ){
                    continue;
                }
                int cost=Math.max(Math.abs(heights[row][col]-heights[row+neighR][col+neighC]),dist[row][col]);

                if(cost<dist[row+neighR][col+neighC]){
                    //update the distance and store inside the priority queue.
                    dist[row+neighR][col+neighC]=cost;
                    pq.add(new Info(cost,row+neighR,col+neighC));
                }
            }
        }
        return dist[heights.length-1][heights[0].length-1];
    }
}