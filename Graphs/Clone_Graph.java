/*
// Definition for a Node.
class Node {
    public int val;
    public List<Node> neighbors;
    public Node() {
        val = 0;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val) {
        val = _val;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val, ArrayList<Node> _neighbors) {
        val = _val;
        neighbors = _neighbors;
    }
}
*/

class Solution {

    // Approach : Use DFS and HashMap.
    
    // starting with DFS, take first element 1, create a new node with same value and insert into hashmap.
    // traverse it's neigh and check whether there is any neigh which is already in hm, if not the thn recursively call func and add the node which returns, to get the new memory element.
    // if already present then, direct add directly add hm.get(neigh).

    public Node dfsUtil(Node node,HashMap<Node,Node> hm){
        Node newNode=new Node(node.val);
        hm.put(node,newNode);

        //traverse through the neighbours.
        for(Node neigh:node.neighbors){
            if(hm.containsKey(neigh)){
                //already present
                newNode.neighbors.add(hm.get(neigh));
            }else{
                //not present
                newNode.neighbors.add(dfsUtil(neigh,hm));
            }
        }return newNode;
    }

    public Node cloneGraph(Node node) {
        if(node==null){
            return null;
        }
        HashMap<Node,Node> hm=new HashMap<>();
        return dfsUtil(node,hm);
    }
}