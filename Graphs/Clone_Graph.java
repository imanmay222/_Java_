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