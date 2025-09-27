// Name:		  William VanWinkle
// Class:	  CS 3305/W02
// Term:		  Fall 2024
// Instructor:  Sharon Perry
// Assignment:  11-Part-1-Prim

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

public class Prims {

    int[][] adj_matrix;

    Prims(int[][] adj_matrix) {
        this.adj_matrix = adj_matrix;
    }

    public ArrayList<int[]> prims(){
        //start at node A/0
        int node = 0;
        Set<Integer> visited = new HashSet<>();
        ArrayList<int[]> MST = new ArrayList<>();

        visited.add(node);

        while(visited.size() < adj_matrix.length){
            System.out.println("visited nodes: " + visited);
            int[] edge = smallest_edge(visited);
            MST.add(edge);
            visited.add(edge[1]);
        }

        return MST;
    }

    public int[] smallest_edge(Set<Integer> visited){
        int minimum_edge = Integer.MAX_VALUE;
        int start_node = 0;
        int end_node =0;

        //for each node in visited
        for(int node : visited){
            start_node = node;
            for(int i =0; i < adj_matrix.length; i++){
                int node_edge = adj_matrix[node][i];
                if (!visited.contains(i) && node_edge != 0){
                    if(node_edge < minimum_edge){
                        minimum_edge = node_edge;
                        end_node = i;
                    }
                }
            }
        }

        return new int[]{start_node, end_node, minimum_edge};
    }

    public static void main(String[] args) {
        int [][] adj_matrix = {
                // A B C D E F G H
                {0,0,4,0,0,7,0,0}, //A
                {0,0,0,0,9,0,0,3}, //B
                {4,0,0,3,0,2,9,0}, //C
                {0,0,3,0,3,0,7,0}, //D
                {0,9,0,3,0,0,2,7}, //E
                {7,0,2,0,0,0,8,0}, //F
                {0,0,9,7,2,8,0,3}, //G
                {0,3,0,0,7,0,8,0}  //H
        };

        System.out.println("Prims Algorithm: ");
        Prims graph = new Prims(adj_matrix);

        ArrayList<int[]> edges = graph.prims();
        int total_edge_weight = 0;
        for (int[] edge : edges) {
            total_edge_weight += edge[2];
            System.out.println(edge[0] + " " + edge[1]);
        }
        System.out.println("Total edge weight: " + total_edge_weight);
    }
}
