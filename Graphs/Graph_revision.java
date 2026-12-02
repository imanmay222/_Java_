import java.util.*;
import java.util.LinkedList;

public class Graph_revision {
    static class Edge{
        int src;
        int dest;
        public Edge(int src,int dest){
            this.src=src;
            this.dest=dest;
        }
    }

    public static void BFS(ArrayList<Edge> graph[],int src,int V){
        Queue<Integer> q1=new LinkedList<>();
        q1.add(src);
        boolean vis[]=new boolean[V];
        while(!q1.isEmpty()){
            int curr=q1.remove();
            if(!vis[curr]){
                System.out.println(curr+" ");
                vis[curr]=true;
                //traverse the neighbours
                for(int i=0;i<graph[curr].size();i++){
                    Edge e=graph[curr].get(i);
                    q1.add(e.dest);
                }
            }
        }
    }


    //strongly connected component.
    public static void DFS(ArrayList<Edge> graph[],int V){
        boolean vis[]=new boolean[V];
        for(int i=0;i<vis.length;i++){
            if(!vis[i]){
                dfsUtil(graph,i,vis);
            }
        }
    }

    public static void dfsUtil(ArrayList<Edge> graph[],int src,boolean vis[]){
        vis[src]=true;
        System.out.print(src+" ");
        //traverse the immediate neighbour which is unvisited.
        for(int i=0;i<graph[src].size();i++){
            Edge e=graph[src].get(i);
            if(!vis[e.dest]){
                dfsUtil(graph, e.dest, vis);
            }
        }
    }

    public static boolean CycleDFS(ArrayList<Edge> graph[],int V){
        boolean vis[]=new boolean[V];
        for(int i=0;i<vis.length;i++){
            if(!vis[i]){
                if(isCycleDFSUtil(graph, i, -1, vis)){
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean isCycleDFSUtil(ArrayList<Edge> graph[],int curr,int par,boolean vis[]){
        //mark the curr as true.
        vis[curr]=true;
        
        //check the condition for being cycle.
        for(int i=0;i<graph[curr].size();i++){
            Edge e=graph[curr].get(i);
            if(vis[e.dest] && e.dest==par){
                continue;
            }else if(vis[e.dest] && e.dest!=par){
                return true;
            }else if(!vis[e.dest]){
                //normal DFS
                if(isCycleDFSUtil(graph, e.dest, curr, vis)){
                    return true;
                }
            }
        }return false;
    }

    public static void main(String args[]){
        int V=7;
        ArrayList<Edge> graph[]=new ArrayList[V];
        for(int i=0;i<V;i++){
            graph[i]=new ArrayList<>();
        }

        // adding manually
        graph[0].add(new Edge(0, 1));
        graph[0].add(new Edge(0, 2));

        graph[1].add(new Edge(1, 0));

        graph[2].add(new Edge(2, 0));
        graph[2].add(new Edge(2, 4));

        graph[3].add(new Edge(3, 1));
        graph[3].add(new Edge(3, 4));
        graph[3].add(new Edge(3, 5));

        graph[4].add(new Edge(4, 3));
        graph[4].add(new Edge(4, 2));
        graph[4].add(new Edge(4, 5));

        graph[5].add(new Edge(5, 3));
        graph[5].add(new Edge(4, 4));
        graph[5].add(new Edge(4, 6));

        graph[6].add(new Edge(6, 5));


        // BFS(graph, 0, V);
        

        // dfsUtil(graph, 0,new boolean[7]);
        System.out.println(CycleDFS(graph, 7));
    }
}
