/*
Definition for a Node.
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
    Map<Node, Node> nodes = new HashMap<>();
    public Node cloneGraph(Node node) {
        if (node == null) return null;
        if (nodes.containsKey(node)) return nodes.get(node);
        
        var neighbors = new ArrayList<Node>();
        var newNode = new Node(node.val, neighbors);
        nodes.put(node, newNode);

        for (Node ne : node.neighbors) {
            var newNeighbor = cloneGraph(ne);
            newNode.neighbors.add(newNeighbor);
        }

        return newNode;
    }

}                  