class Solution {
    public List<String> findAllRecipes(String[] recipes, List<List<String>> ingredients, String[] supplies) {

        
        // we will be using the concept of HashMap to build the indegree and the adjancency list.
        HashMap<String,List<String>> graph=new HashMap<>();
        HashMap<String,Integer> indegree=new HashMap<>();

        //build the graph.
        for(int i=0;i<recipes.length;i++){
            String recipe=recipes[i];

            //traverse the same.
            for(int j=0;j<ingredients.get(i).size();j++){
                String src=ingredients.get(i).get(j);
                graph.putIfAbsent(src,new ArrayList<>());
                graph.get(src).add(recipe);

                if(indegree.containsKey(recipe)){
                    int ct=indegree.get(recipe);
                    indegree.put(recipe,ct+1);
                }else{
                    indegree.put(recipe,1);
                }
            }
        }

        HashMap<String,Boolean> vis=new HashMap<>();
        
        //using the BFS Kahn's algorithm--- .
        Queue<String> q1=new LinkedList<>();

        for(int i=0;i<supplies.length;i++){
            //insert into the queue.
            q1.add(supplies[i]);
        }

        List<String> list=new ArrayList<>();

        while(!q1.isEmpty()){
            String curr=q1.remove();
            vis.putIfAbsent(curr,true); //marking the string visited as present in hashmap.
            //traverse the neighbours.
            List<String> neigh=graph.get(curr); 

            //check this : null pointer exception. 
            if(neigh==null){
                continue;
            }
            for(int i=0;i<neigh.size();i++){
                String n=neigh.get(i);
                if(!vis.containsKey(n)){
                    int ct=indegree.get(n);
                    indegree.put(n,ct-1);
                    if(ct-1==0){
                        list.add(n);
                        q1.add(n);
                    }
                }
            }
        } return list;
    }
}