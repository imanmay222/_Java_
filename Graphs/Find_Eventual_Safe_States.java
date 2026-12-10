class Solution {
    Stack<Integer> st=new Stack<>();


    //same as topolocal sorting.
    public boolean dfs(int graph[][],int curr,boolean vis[],boolean stack[]){
        vis[curr]=true;
        stack[curr]=true;
        for(int i=0;i<graph[curr].length;i++){
            int neigh=graph[curr][i];

            if(stack[neigh]){
                //cycle
                return true;
            }else if(!vis[neigh] && dfs(graph,neigh,vis,stack)){
                return true;
            }
        }

        st.push(curr);
        stack[curr]=false;
        return false;
    }
    public List<Integer> eventualSafeNodes(int[][] graph) {
        int n=graph.length;

        boolean vis[]=new boolean[n];
        boolean stack[]=new boolean[n];

        for(int i=0;i<n;i++){
            if(!vis[i]){
                if(dfs(graph,i,vis,stack)){
                    continue;
                }
            }
        }
        List<Integer> ans=new ArrayList<>();
        int k=0;
        while(!st.isEmpty()){
            ans.add(st.pop());
        }
        Collections.sort(ans);
        return ans;
    }
}