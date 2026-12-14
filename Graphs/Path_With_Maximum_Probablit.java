class Solution {
    class Info implements Comparable<Info>{
        int n;
        double wt;

        public Info(int n,double wt){
            this.n=n;
            this.wt=wt;
        }

        @Override 
        public int compareTo(Info s2){
            return Double.compare(s2.wt,this.wt);
        }
    }

    //approach is simple --> Dijktra's Algorithm. 
    // 1. init all the probablity with 0. 
    // start_node will be of distacne 1.
    // Do the simple dijktra's algorithm , 
    // only change : the condition with opposite sign which maximizes the condition and (*) the wt with the src node. 
    public double maxProbability(int n, int[][] edges, double[] succProb, int start_node, int end_node) {
        List<Info> graph[]=new ArrayList[n];

        for(int i=0;i<n;i++){
            graph[i]=new ArrayList<>();
        }

        for(int i=0;i<edges.length;i++){
            int a=edges[i][0];
            int b=edges[i][1];
            double wt=succProb[i];

            graph[a].add(new Info(b,wt));
            graph[b].add(new Info(a,wt));
        }

        //init the distance 
        double dist[]=new double[n];
        Arrays.fill(dist,0);
        dist[start_node]=1;

        PriorityQueue<Info> pq=new PriorityQueue<>();
        boolean vis[]=new boolean[n];
        pq.add(new Info(start_node,1));

        while(!pq.isEmpty()){
            Info curr=pq.remove();
            vis[curr.n]=true;

            for(int i=0;i<graph[curr.n].size();i++){
                Info neigh=graph[curr.n].get(i);
                if(!vis[neigh.n] && dist[neigh.n]<dist[curr.n]*neigh.wt){
                    dist[neigh.n]=dist[curr.n]*neigh.wt;
                    pq.add(new Info(neigh.n,dist[neigh.n]));
                }
            }
        }return dist[end_node];
    }
}