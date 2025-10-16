package DSA.Graphs;

import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;

class Pairs2 implements Comparable<Pairs2>
{
    int vertex;
    int acquiringVertex;
    int weight;

    public Pairs2(int vertex, int acquiringVertex, int weight) {
        this.vertex = vertex;
        this.acquiringVertex = acquiringVertex;
        this.weight = weight;
    }

    @Override
    public int compareTo(Pairs2 o) {
        return this.weight-o.weight;
    }
}
public class PrimsAlgo {
    //Prims algo works on the basis of minimum spanning tree(MST)
    //Spanning tree: Its a subgraph that is of type tree that means from each vertex all the other vertices are reachable and connected
    // and it'll be acyclic(cycle will not be found) and the subgraph will be spanning(means all vertices will include in it)
    //Now Min spanning tree means of all the spanning tree(subgraph) possible from a graph, the one whose edges sum is min will be
    //called MST.

    //Now the problem statement
    //1. You are given a graph and a source vertex. The vertices represent computers and the
    // edges represent length of LAN wire required to connect them.
    //2. You are required to find the minimum length of wire required to connect all PCs over a network. Print the
    // output in terms of which all PCs need to be connected, and the length of wire between them.


    public static void main(String[] args) {
        int nodes=7;
        int edges=8;
        List<String> detailList=new ArrayList<>();
        detailList.add("0 1 10");
        detailList.add("1 2 10");
        detailList.add("2 3 10");
        detailList.add("0 3 40");
        detailList.add("3 4 2");
        detailList.add("4 5 3");
        detailList.add("5 6 3");
        detailList.add("4 6 8");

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

        int source=0;
        PriorityQueue<Pairs2> queue=new PriorityQueue<>();
        queue.add(new Pairs2(source,-1,0));

        boolean[] visited=new boolean[nodes];
        while (queue.size()>0)
        {
            Pairs2 computer = queue.remove();
            if(visited[computer.vertex]==true)
            {
                continue;
            }
            if(computer.acquiringVertex!=-1)
            {
                System.out.println("["+computer.acquiringVertex+" - "+computer.vertex+" @ "+computer.weight+"]");
            }
            visited[computer.vertex]=true;

            for (Edge edge:
                 graph[computer.vertex]) {
                if(visited[edge.neighbour]==false)
                {
                    queue.add(new Pairs2(edge.neighbour,computer.vertex,edge.weight));
                }
            }
        }
    }
}
