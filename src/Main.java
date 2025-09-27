import java.util.ArrayList;
import java.util.List;

public class Main {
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
