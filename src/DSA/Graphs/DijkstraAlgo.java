package DSA.Graphs;

import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;

class Pairs implements Comparable<Pairs>
{
    int vertex;
    String pathSoFar;
    int weightSoFar;

    public Pairs(int vertex, String pathSoFar, int weightSoFar) {
        this.vertex = vertex;
        this.pathSoFar = pathSoFar;
        this.weightSoFar = weightSoFar;
    }

    @Override
    public int compareTo(Pairs o) {
        return this.weightSoFar-o.weightSoFar;
    }
}
public class DijkstraAlgo {

    //This algo calculates the min distance/weight to each node from starting node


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
        PriorityQueue<Pairs> queue=new PriorityQueue<>();
        queue.add(new Pairs(source,source+"",0));

        boolean[] visited=new boolean[nodes];

        while (queue.size()>0)
        {
            Pairs removedNode = queue.remove();
            if(visited[removedNode.vertex]==true)
            {
                continue;
            }

            System.out.println("Node:"+removedNode.vertex+" pathSoFar:"+removedNode.pathSoFar+" smallest path:"+removedNode.weightSoFar);
            visited[removedNode.vertex]=true;
            for (Edge edge :
                    graph[removedNode.vertex]) {
                if (visited[edge.neighbour] == false)
                {
                    queue.add(new Pairs(edge.neighbour,removedNode.pathSoFar+edge.neighbour,removedNode.weightSoFar+edge.weight));
                }
            }
        }

    }
}
