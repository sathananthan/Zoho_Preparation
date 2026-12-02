
import java.util.*;

public class Clone_Graph {

    static class Node {
        public int val;
        public List<Node> neighbors;

        public Node(int val) {
            this.val = val;
            this.neighbors = new ArrayList<>();
        }
    }

    public static Node cloneGraph(Node node) {

        HashMap<Node, Node> map = new HashMap<>();

        return dfs(node, map);
    }

    private static Node dfs(Node node, HashMap<Node, Node> map) {

        // Empty graph
        if (node == null) {
            return null;
        }

        // Already copied this node
        if (map.containsKey(node)) {
            return map.get(node);
        }

        // Create a new copy
        Node copy = new Node(node.val);

        // Remember original -> copy BEFORE exploring neighbors
        map.put(node, copy);

        // Copy all neighbors
        for (Node neighbor : node.neighbors) {

            Node copiedNeighbor = dfs(neighbor, map);

            copy.neighbors.add(copiedNeighbor);
        }

        return copy;
    }

    // Build a graph from an adjacency list
    public static Node buildGraph(int[][] adjList) {

        if (adjList.length == 0) {
            return null;
        }

        Node[] nodes = new Node[adjList.length + 1];

        // Create all nodes
        for (int i = 1; i <= adjList.length; i++) {
            nodes[i] = new Node(i);
        }

        // Connect neighbors
        for (int i = 0; i < adjList.length; i++) {
            for (int neighbor : adjList[i]) {
                nodes[i + 1].neighbors.add(nodes[neighbor]);
            }
        }

        return nodes[1];
    }

    // Print graph as an adjacency list
    public static void printGraph(Node node) {

        if (node == null) {
            System.out.println("[]");
            return;
        }

        HashSet<Node> visited = new HashSet<>();
        Queue<Node> queue = new LinkedList<>();

        queue.offer(node);
        visited.add(node);

        List<List<Integer>> result = new ArrayList<>();

        while (!queue.isEmpty()) {

            Node current = queue.poll();

            List<Integer> neighbors = new ArrayList<>();

            for (Node neighbor : current.neighbors) {

                neighbors.add(neighbor.val);

                if (!visited.contains(neighbor)) {
                    visited.add(neighbor);
                    queue.offer(neighbor);
                }
            }

            result.add(neighbors);
        }

        System.out.println(result);
    }

    public static void main(String[] args) {

        int[][] adjList = {
            {2},
            {1, 3},
            {2}
        };

        Node original = buildGraph(adjList);

        Node cloned = cloneGraph(original);

        System.out.print("Original graph: ");        //it print neighbors only. adjList = [[2],[1,3],[2]]
                                                                            // 1 → 2
                                                                            // 2 → 1, 3
                                                                            // 3 → 2
        printGraph(original);

        System.out.print("Cloned graph: ");
        printGraph(cloned);

        System.out.println(
            "Same starting node? " + (original == cloned)
        );
    }
}
