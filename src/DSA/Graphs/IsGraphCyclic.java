package DSA.Graphs;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;

class Pair2{
    int vertex;
    String pathSoFar;

    public Pair2(int vertex, String pathSoFar) {
        this.vertex = vertex;
        this.pathSoFar = pathSoFar;
    }
}

public class IsGraphCyclic {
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

        boolean[] visited=new boolean[nodes];
        ArrayDeque<Pair2> queue=new ArrayDeque<>();
        boolean isCyclic=false;
        for (int i=0;i<nodes;i++)
        {
            queue.add(new Pair2(i,i+""));
            if(visited[i]==false)
            {
                isCyclic=isCyclic(graph,i,queue,visited);
            }
        }
        if (isCyclic)
            System.out.println("Graph is cyclic");
        else
            System.out.println("Graph not cyclic");
    }

    private static boolean isCyclic(ArrayList<Edge>[] graph, int src, ArrayDeque<Pair2> queue, boolean[] visited) {
        while (queue.size() > 0) {
            Pair2 remPair = queue.removeFirst();
            if (visited[remPair.vertex] == true) {
                return true;
            }
            visited[remPair.vertex] = true;

            for (Edge e :
                    graph[remPair.vertex]) {
                if (visited[e.neighbour] == false)
                {
                    queue.add(new Pair2(e.neighbour, remPair.pathSoFar+e.neighbour));
                }
            }

        }
        return false;
    }

}
