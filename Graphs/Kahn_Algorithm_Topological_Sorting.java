class Solution {

    public int[] findOrder(int numCourses, int[][] prerequisites) {
        //form the indegree array. 
        int indeg[]=new int[numCourses];
        List<Integer> graph[]=new ArrayList[numCourses];
        for(int i=0;i<numCourses;i++){
            graph[i]=new ArrayList<>();
        }

        for(int i=0;i<prerequisites.length;i++){
            int src=prerequisites[i][1];
            int dest=prerequisites[i][0];
            graph[src].add(dest);

            indeg[dest]++;
        }




        Queue<Integer> q1=new LinkedList<>();
        //add in the queue which has index of 0 indeg
        for(int i=0;i<indeg.length;i++){
            if(indeg[i]==0){
                q1.add(i);
            }
        }

        int res[]=new int[numCourses];
        int k=0;

        //using bfs --> Kahn's algorithm.
        while(!q1.isEmpty()){
            int curr=q1.remove();
            res[k++]=curr;

            //traverse the neigh.
            for(int i=0;i<graph[curr].size();i++){
                int neigh=graph[curr].get(i);
                indeg[neigh]--;
                if(indeg[neigh]==0){
                    q1.add(neigh);
                }
            }
        } return k==numCourses?res:new int[0]; //cycle checking. 
    }
}