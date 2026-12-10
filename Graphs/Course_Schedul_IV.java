class Solution {

    boolean pathExists(List<Integer> graph[], int src,int dest,boolean vis[]){
        if(src==dest){
            return true;
        }

        vis[src]=true;
        for(int i=0;i<graph[src].size();i++){
            int neigh=graph[src].get(i);
            if(!vis[neigh] && pathExists(graph,neigh,dest,vis)){
                return true;
            }
        }

        return false;
    }
    public List<Boolean> checkIfPrerequisite(int numCourses, int[][] prerequisites, int[][] queries) {
        List<Integer> graph[]=new ArrayList[numCourses];
        for(int i=0;i<numCourses;i++){
            graph[i]=new ArrayList<>();
        }

        for(int i=0;i<prerequisites.length;i++){
            int a=prerequisites[i][0];
            int b=prerequisites[i][1];
            graph[a].add(b);
        }

        List<Boolean> list=new ArrayList<>();
        for(int k=0;k<queries.length;k++){
            int src=queries[k][0];
            int dest=queries[k][1];
            list.add(pathExists(graph,src,dest,new boolean[numCourses]));
        }return list;
    }
}