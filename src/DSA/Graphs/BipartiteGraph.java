package DSA.Graphs;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Pair3{
    int vertex;
    String pathSoFar;
    int level;

    public Pair3(int vertex, String pathSoFar, int level) {
        this.vertex = vertex;
        this.pathSoFar = pathSoFar;
        this.level = level;
    }
}

public class BipartiteGraph {
    //A graph is bipartite if:
    //  It's possible to divide the vertices into 2 mutually exclusive(set has unique vertices i.e. no set has any same vertex)
    //  and mutually exhaustive(both sets combined have all the vertices) sets
    //  And all the edges are across sets.

    //For solution:
    //We check if graph is cyclic
    //If its even cycle then its bipartite
    //If its odd then its not

    //Watch Pepcode video for more clarity
    public static void main(String[] args) {
        int nodes=4;
        int edges=4;
        List<String> detailList=new ArrayList<>();
        detailList.add("0 1 10");
        detailList.add("1 2 10");
        detailList.add("2 3 10");
        detailList.add("0 3 10");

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

        int[] visited=new int[nodes];
        Arrays.fill(visited,-1);
        boolean isBipartite=false;
        for(int i=0;i<nodes;i++)
        {
            if(visited[i]==-1) {
                isBipartite = bipartite(graph, i, visited);
            }
            if(!isBipartite)
            {
                System.out.println("Not Bipartite");
                return;
            }
        }

        System.out.println("Is Bipartite Graph");
    }

    private static boolean bipartite(ArrayList<Edge>[] graph, int src, int[] visited) {
        ArrayDeque<Pair3> queue=new ArrayDeque<>();
        queue.add(new Pair3(src,src+"",0));

        while (queue.size()>0)
        {
            Pair3 removedPair = queue.removeFirst();
            if(visited[removedPair.vertex]!=-1)
            {
                if(removedPair.level!=visited[removedPair.vertex])
                    return false;
            }
            visited[removedPair.vertex]=removedPair.level;
            for (Edge edge :
                    graph[removedPair.vertex]) {
                if (visited[edge.neighbour] == -1)
                {
                    queue.add(new Pair3(edge.neighbour,removedPair.pathSoFar+edge.neighbour,removedPair.level+1));
                }
            }
        }
        return true;
    }
}
