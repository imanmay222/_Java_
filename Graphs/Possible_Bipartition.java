class Solution {
    public boolean possibleBipartition(int n, int[][] dislikes) {
        //first change the edges into adjancency list.
        List<Integer> graph[]=new ArrayList[n+1];
        for(int i=0;i<n+1;i++){
            graph[i]=new ArrayList<>();
        }

        for(int i=0;i<dislikes.length;i++){
            int src=dislikes[i][0];
            int dest=dislikes[i][1];

            graph[src].add(dest);
            graph[dest].add(src);
        }
        
        Queue<Integer> q1=new LinkedList<>();
        int color[]=new int[n+1];
        Arrays.fill(color,-1);
        boolean vis[]=new boolean[n+1];

        //loop for the disconnected component traversing.
        for(int k=1;k<=n;k++){

            //check if we have already vis the node, if not then only go and add into the queue and mark visited. else continue to the next unvisited node.
            if(vis[k]){
                continue;
            }
            vis[k]=true;
            q1.add(k);
            color[k]=1;

            while(!q1.isEmpty()){
                int curr=q1.remove();
                //traverse the neighbour.
                for(int i=0;i<graph[curr].size();i++){
                    int neigh=graph[curr].get(i);

                    if(vis[neigh] && color[curr]==color[neigh]){
                        return false;
                    }else if(!vis[neigh] && color[neigh]==-1){
                        vis[neigh]=true;
                        q1.add(neigh);
                        color[neigh]=color[curr]==1?2:1; //ternary operator 
                    }
                }
            }
        }return true;
    }
}