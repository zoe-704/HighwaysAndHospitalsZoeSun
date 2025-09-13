import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Stack;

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

    static ArrayList<LinkedList<Integer>> adj = new ArrayList<>();
    static boolean[] vis;
    /**
     * TODO: Complete this function, cost(), to return the minimum cost to provide
     *  hospital access for all citizens in Menlo County.
     */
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
            return n * hospitalCost;
        }
        // Initialize undirected graph for cities that can be connected by highway
        for (int city[] : cities) {
            adj.get(city[0]).add(city[1]);
            adj.get(city[1]).add(city[0]);
        }
        int ans = 0;
        for (int i = 0; i < n; i++) {
            ans+= DFS(i);
        }


        return ans;
    }
}
