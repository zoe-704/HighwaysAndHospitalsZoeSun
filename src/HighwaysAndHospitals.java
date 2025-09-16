import java.util.ArrayList;
import java.util.Stack;

/**
 * Highways & Hospitals
 * A puzzle created by Zach Blick
 * for Adventures in Algorithms
 * at Menlo School in Atherton, CA
 *
 * Completed by: Zoe Sun
 *
 */

public class HighwaysAndHospitals {

    static ArrayList<ArrayList<Integer>> adj;
    static boolean[] vis;

    // DFS that traverses a chunk of the graph
    public static long DFS(Integer node){
        if (vis[node]) return 0;
        long counter = 0;
        Stack<Integer> stack = new Stack<>();
        stack.push(node);
        vis[node] = true;
        counter++;
        // While stack isn't empty
        while (!stack.isEmpty()) {
            // Node at top of stack
            int cur = stack.pop();
            // Iterate through each unvisited neighbor of current node
            for (Integer neighbor : adj.get(cur)) {
                if (!vis[neighbor]) {
                    stack.push(neighbor);
                    vis[neighbor] = true; // Mark as visited
                    counter++; // increment counter for min num of edges for each disjoint part of graph
                }
            }
        }
        return counter;
    }
    public static long cost(int n, int hospitalCost, int highwayCost, int[][] cities) {
        vis = new boolean[n];
        if (hospitalCost <= highwayCost) {
            return (long) n * (long) hospitalCost;
        }
        adj = new ArrayList<>(n);
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        // Initialize graph for cities with highways as edges
        for (int[] city : cities) {
            int u = city[0] - 1; // 0 index
            int v = city[1] - 1;
            adj.get(u).add(v);
            adj.get(v).add(u); // undirected

        }
        long ans = 0;

        // Calculate cost
        for (int i = 0; i < n; i++) {
            if (!vis[i]) {
                long result = DFS(i) - 1;
                ans += (long) hospitalCost + result * (long) highwayCost;
            }
        }

        return ans;
    }
}
