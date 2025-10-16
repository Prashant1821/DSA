package DSA.Graphs;

import java.util.ArrayList;
import java.util.List;

public class Edge {
    int source;
    int neighbour;
    int weight;

    public Edge(int source, int neighbour, int weight) {
        this.source = source;
        this.neighbour = neighbour;
        this.weight = weight;
    }

    @Override
    public String toString() {
        return "Edge{" +
                "source=" + source +
                ", neighbour=" + neighbour +
                ", weight=" + weight +
                '}';
    }
}
