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
    // Final Version: MST UnionFind Approach
    public static class UnionFind {
        // Create arrays for UnionFind
        private final int[] parent;
        private final int[] size;

        public UnionFind(int n) {
            // Initialize arrays
            parent = new int[n+1];
            size = new int[n+1];
            for (int i = 1; i <= n; i++) {
                parent[i] = i;
                size[i] = 1; // None of the nodes have children yet
            }
        }
        public int find(int i) { // Path compression
            // Return if node is root
            if (parent[i] == i) {
                return i;
            }
            // Recursively find parent node
            return find(parent[i]);
        }

        public void union(int i, int j) { // Union by size
            // Find root of i and j
            int rootI = find(i), rootJ = find(j);
            // Weight balancing when uniting two subtrees to make the tree of greater order the root of the other
            // Have the same root already
            if (rootI == rootJ) return;
            // Make j i's root
            if (size[rootI] < size[rootJ]) {
                parent[rootI] = rootJ;
                size[rootI] += size[rootI];
            } else { // Make i j's root
                parent[rootJ] = rootI;
                size[rootI] += size[rootJ];
            }
        }
    }
    public static long cost(int n, int hospitalCost, int highwayCost, int[][] cities) {
        // Edge case: hospitals are cheaper or equal to highways (build 1 in each city)
        if (hospitalCost <= highwayCost) {
            return (long) n * hospitalCost;
        }
        // Otherwise: 1 hospital and highways per connected component
        UnionFind uf = new UnionFind(n);
        for (int[] edge : cities) {
            uf.union(edge[0], edge[1]);
        }

        // Count sizes of connected components
        int[] components = new int[n + 1]; // Stores the number of cities in the component whose root is index value
        for (int i = 1; i <= n; i++) {
            int root = uf.find(i);
            components[root]++; // Increment size for this component
        }
        long ans = 0;
        for (int i = 1; i <= n; i++) {
            if (components[i] > 0) { // Skip nodes that are not roots
                // Calculate cost of a connected component and add to total
                long numHighways = components[i] - 1;
                int numHospitals = 1;
                ans += ((numHighways*highwayCost) + (numHospitals*hospitalCost));
            }
        }
        return ans;
    }

    /* V1: DFS APPROACH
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
     */
}
