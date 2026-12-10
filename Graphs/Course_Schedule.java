class Solution {
    public boolean hasCycle(List<Integer> graph[],int curr,boolean vis[],boolean stack[]){
        vis[curr]=true;
        stack[curr]=true; 

        //traverse the neighbours
        for(int i=0;i<graph[curr].size();i++){
            int neigh=graph[curr].get(i);

            if(stack[neigh]){
                //if present in stack already then definitely a cycle 
                return true;
            } if(!vis[neigh] && hasCycle(graph,neigh,vis,stack)){
                return true;
            }
        }

        stack[curr]=false;
        return false;
    }
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        //first convert into adjancency list.

        List<Integer> graph[]=new ArrayList[numCourses];
        for(int i=0;i<numCourses;i++){
            graph[i]=new ArrayList<>();
        }

        //convert the edge into Adjancecny list.
        for(int i=0;i<prerequisites.length;i++){
            int a=prerequisites[i][0];
            int b=prerequisites[i][1];

            graph[b].add(a);
        }

        boolean vis[]=new boolean[numCourses];
        boolean stack[]=new boolean[numCourses];

        for(int i=0;i<numCourses;i++){
            if(!vis[i]){
                if(hasCycle(graph,i,vis,stack)){
                    return false; //n ot able to take as cycle exisits.
                }
            }
        }return true; // able to take the course as no cycle exists.
    }
}