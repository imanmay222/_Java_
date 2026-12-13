class Solution {

    class Info{
        int src,dest,wt;
        public Info(int src,int dest,int wt){
            this.src=src;
            this.dest=dest;
            this.wt=wt;
        }
    }

    class Pair implements Comparable<Pair>{
        int node,path;
        public Pair(int node,int path){
            this.node=node;
            this.path=path;
        }

        @Override
        public int compareTo(Pair s2){
            return this.path-s2.path;
        }
    }

    public int networkDelayTime(int[][] times, int n, int k) {
        List<Info> graph[]=new ArrayList[n+1];

        for(int i=0;i<n+1;i++){
            graph[i]=new ArrayList<>();
        }

        for(int i=0;i<times.length;i++){
            int src=times[i][0];
            int dest=times[i][1];
            int wt=times[i][2];

            graph[src].add(new Info(src,dest,wt));
        }

        //implementing the solution using dijktra's solution.
        int dist[]=new int[n+1];

        for(int i=0;i<n+1;i++){
            dist[i]=Integer.MAX_VALUE;
        }

        dist[k]=0; //src
        boolean vis[]=new boolean[n+1];
        Arrays.fill(vis,false);
        PriorityQueue<Pair> pq=new PriorityQueue<>();
        pq.add(new Pair(k,0));

        while(!pq.isEmpty()){
            Pair curr=pq.remove();
            if(!vis[curr.node]){
                //if not visited, thn make it visited and explore it's neighbour.
                vis[curr.node]=true;
                int s=curr.node;
                for(int i=0;i<graph[s].size();i++){
                    Info cur=graph[s].get(i);
                    if(dist[cur.src]+cur.wt<dist[cur.dest]){
                        dist[cur.dest]=dist[cur.src]+cur.wt;
                        pq.add(new Pair(cur.dest,dist[cur.dest]));
                    }
                }
            }
        }

        //find the max of the distance array and return. 
        int max=-1;
        for(int i=1;i<dist.length;i++){
            if(dist[i]==Integer.MAX_VALUE){
                return -1;
            }
            if(dist[i]>max){
                max=dist[i];
            }
        }return max;
    }
}