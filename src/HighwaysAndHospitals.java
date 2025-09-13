import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Stack;
import java.util.Vector;

/**
 * Highways & Hospitals
 * A puzzle created by Zach Blick
 * for Adventures in Algorithms
 * at Menlo School in Atherton, CA
 *
 * Completed by: [YOUR NAME HERE]
 *
 */

public class HighwaysAndHospitals {

    static ArrayList<ArrayList<Integer>> adj;
    static boolean[] vis;

    // go through each chunk and mark as vis
// find min steps to go through each chunk
// returns size of the graph + min num of edges if visited, break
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

        /*use a stack for LIFO
        While the stack is not empty:
        Pop a node from the top of the stack.
        Perform any desired operation on the current node (e.g., print its value).
        For each unvisited neighbor of the current node:
        Mark the neighbor as visited.
        Push the neighbor onto the stack.*/

    }
    public static long cost(int n, int hospitalCost, int highwayCost, int cities[][]) {
        vis = new boolean[n];
        if (hospitalCost <= highwayCost) {
            return (long) n * (long) hospitalCost;
        }
        adj = new ArrayList<>(n);
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        // Initialize undirected graph for cities that can be connected by highway
        for (int city[] : cities) {
            int u = city[0] - 1; // 0 index
            int v = city[1] - 1;
            adj.get(u).add(v);
            adj.get(v).add(u);

        }
        long ans = 0;
        // minimize cost
        for (int i = 0; i < n; i++) {
            if (!vis[i]) {
                long result = DFS(i) - 1;
                ans += (long) hospitalCost + result * (long) highwayCost;
            }
        }

        return ans;
    }
}
