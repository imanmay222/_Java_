class Solution {
    Stack<Integer> st=new Stack<>();
    public boolean topological(List<Integer> graph[],int curr,boolean vis[],boolean stack[]){
        vis[curr]=true;
        stack[curr]=true;

        //traverse the neighbour.
        for(int i=0;i<graph[curr].size();i++){
            int neigh=graph[curr].get(i);
            if(stack[neigh]){
                return true; //cycle so topological not possible.
            }else if(!vis[neigh] && topological(graph,neigh,vis,stack)){
                return true;
            }
        }

        st.push(curr); //push at the end when no neigh is present.
        stack[curr]=false;
        return false; //no cycle present.

    }
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        //topological sorting . we will use dfs with stack concept to find the topological answer.

        //push into the stack when there is no neighbouring element found. 

        //atlast pop the stack to get the answer.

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

        //connected components
        int ans1[]=new int[0];
        for(int i=0;i<numCourses;i++){
            if(!vis[i]){
                if(topological(graph,i,vis,stack)){
                    return ans1; //returning empty array as cycle exists.
                }
            }
        }

        //no cycle--> return the correct order.
        int ans[]=new int[st.size()];
        int k=0;
        while(!st.isEmpty()){
            ans[k++]=st.pop();
        }

        return ans;
    }
}