package DSA.Graphs;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;

/*A Hamiltonian path, is a path in an undirected or directed graph that visits each vertex exactly once.
      A hamiltonian cycle is a graph in which  there is a path that visits each vertex exactly once and last vertex is connected to source vertex.
        */
public class HamiltonianCycle {
    public static void main(String[] args) {
        int nodes=7;
        int edges=8;
        List<String> detailList=new ArrayList<>();
        detailList.add("0 1 10");
        detailList.add("1 2 10");
        detailList.add("2 3 10");
        detailList.add("0 3 10");
        detailList.add("3 4 10");
        detailList.add("4 5 10");
        detailList.add("5 6 10");
        detailList.add("4 6 10");
        detailList.add("2 5 10");

        ArrayList<Edge>[] graph=new ArrayList[nodes];

        for (int i=0;i<nodes;i++)
        {
            graph[i]=new ArrayList<>();
        }

        for (int i=0;i<detailList.size();i++)
        {
            String[] s = detailList.get(i).split(" ");
            int n1=Integer.valueOf(s[0]);
            int n2=Integer.valueOf(s[1]);
            int wt=Integer.valueOf(s[2]);

            graph[n1].add(new Edge(n1,n2,wt));
            graph[n2].add(new Edge(n2,n1,wt));
        }

        for (List<Edge> e:
                graph) {
            System.out.println(e);
        }


        HashSet<Integer> visited=new HashSet<>();
        int source=0;
        int origin=source;
        String pathCovered=String.valueOf(source);
        hamiltonianCycle(graph,source,pathCovered,visited,origin);
    }

    private static void hamiltonianCycle(ArrayList<Edge>[] graph, int source, String pathCovered, HashSet<Integer> visited, int origin) {
        if(visited.size()==graph.length-1)
        {
            System.out.print(pathCovered);

            boolean isHamiltonCycle=false;
            for (Edge edge :
                    graph[source]) {
                if (edge.neighbour == origin)
                {
                    isHamiltonCycle=true;
                }
            }
            if(isHamiltonCycle)
                System.out.println("-->hamilton cycle");
            else
                System.out.println("-->hamilton path");
            return;
        }

        visited.add(source);
        for (Edge edge :
                graph[source]) {
            if(!visited.contains(edge.neighbour))
            {
                hamiltonianCycle(graph,edge.neighbour,pathCovered+edge.neighbour,visited,origin);
            }
        }
        visited.remove(source);
    }
}
