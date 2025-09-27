// Name:		  William VanWinkle
// Class:	  CS 3305/W02
// Term:		  Fall 2024
// Instructor:  Sharon Perry
// Assignment:  11-Part-2-Kruskal

//https://www.geeksforgeeks.org/kruskals-minimum-spanning-tree-algorithm-greedy-algo-2/

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Kruskal {

    // Defines edge structure
    static class Edge {
        int src, dest, weight;

        public Edge(int src, int dest, int weight)
        {
            this.src = src;
            this.dest = dest;
            this.weight = weight;
        }
    }

    // Defines subset element structure
    static class Subset {
        int parent, rank;

        public Subset(int parent, int rank)
        {
            this.parent = parent;
            this.rank = rank;
        }
    }

    // Starting point of program execution
    public static void main(String[] args)
    {
        int V = 8;
        List<Edge> graphEdges = new ArrayList<Edge>(
                List.of(new Edge(0, 2, 4), //A to C weight 4
                        new Edge(0, 6, 7), //A to F weight 7
                        new Edge(1, 4, 9), //B to E Weight 9
                        new Edge(1, 7, 3), //B to H weight 3
                        new Edge(2, 3, 3), //C to D Weight 3
                        new Edge(2, 5, 2), //C to F Weight 2
                        new Edge(2, 6, 9), //C to G weight 9
                        new Edge(3, 4, 3), //D to E weight 3
                        new Edge(3, 6, 7), //D to G Weight 7
                        new Edge(4, 6, 2), //E to G weight 2
                        new Edge(4, 7, 7), //E to H weight 7
                        new Edge(5, 6, 8), //F to G weight 8
                        new Edge(6, 7, 3)) //G to H weight 3
                        );

        // Sort the edges in non-decreasing order
        // (increasing with repetition allowed)
        graphEdges.sort(new Comparator<Edge>() {
            @Override public int compare(Edge o1, Edge o2)
            {
                return o1.weight - o2.weight;
            }
        });
        System.out.println("Kruskals Algorithm: ");
        kruskals(V, graphEdges);
    }

    // Function to find the MST
    private static void kruskals(int V, List<Edge> edges) {
        int j = 0;
        int noOfEdges = 0;

        // Allocate memory for creating V subsets
        Subset subsets[] = new Subset[V];

        // Allocate memory for results
        Edge results[] = new Edge[V];

        // Create V subsets with single elements
        for (int i = 0; i < V; i++) {
            subsets[i] = new Subset(i, 0);
        }

        // Number of edges to be taken is equal to V-1
        while (noOfEdges < V - 1) {

            // Pick the smallest edge. And increment
            // the index for next iteration
            Edge nextEdge = edges.get(j);
            int x = findRoot(subsets, nextEdge.src);
            int y = findRoot(subsets, nextEdge.dest);

            // If including this edge doesn't cause cycle,
            // include it in result and increment the index
            // of result for next edge
            if (x != y) {
                results[noOfEdges] = nextEdge;
                union(subsets, x, y);
                noOfEdges++;
            }

            j++;
        }

        // Print the contents of result[] to display the
        // built MST
        System.out.println(
                "Following are the edges of the constructed MST:");
        int minCost = 0;
        for (int i = 0; i < noOfEdges; i++) {
            System.out.println(results[i].src + " -- "
                    + results[i].dest + " == "
                    + results[i].weight);
            minCost += results[i].weight;
        }
        System.out.println("Total cost of MST: " + minCost);
    }

    // Function to unite two disjoint sets
    private static void union(Subset[] subsets, int x, int y) {
        int rootX = findRoot(subsets, x);
        int rootY = findRoot(subsets, y);

        if (subsets[rootY].rank < subsets[rootX].rank) {
            subsets[rootY].parent = rootX;
        }
        else if (subsets[rootX].rank
                < subsets[rootY].rank) {
            subsets[rootX].parent = rootY;
        }
        else {
            subsets[rootY].parent = rootX;
            subsets[rootX].rank++;
        }
    }

    // Function to find parent of a set
    private static int findRoot(Subset[] subsets, int i) {
        if (subsets[i].parent == i)
            return subsets[i].parent;

        subsets[i].parent
                = findRoot(subsets, subsets[i].parent);
        return subsets[i].parent;
    }
}
// This code is contributed by Salvino D'sa
