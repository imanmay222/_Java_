class Solution {
    public boolean isBipartite(int[][] graph) {
        //simply perform BFS and use one extra color array.


        //Edge Case : you must remember is : Handle the Disconnected component also.

        
        Queue<Integer> q1=new LinkedList<>();
        boolean vis[]=new boolean[graph.length];
        int colour[]=new int[graph.length];
        Arrays.fill(colour,-1);
        

        for(int k=0;k<graph.length;k++){

            // if there is any disconnected graph, thn it will handle the edge case.
            q1.add(k);
            vis[k]=true;


            while(!q1.isEmpty()){
                int curr=q1.remove();
                // traverse the neighbours
                for(int i=0;i<graph[curr].length;i++){
                    int dest[]=graph[curr];
                    if(!vis[dest[i]] && colour[dest[i]]==-1){
                        //visit the node and push the desti into the queue with the opposite color.
                        vis[dest[i]]=true;
                        if(colour[curr]==1){
                            colour[dest[i]]=2;
                        }else{
                            colour[dest[i]]=1;
                        }
                        q1.add(dest[i]);
                    } else if(vis[dest[i]] && colour[curr]==colour[dest[i]]){
                        return false;
                    }
                }
            }
        }

        return true;
    }
}