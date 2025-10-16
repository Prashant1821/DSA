package DSA.Graphs;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;


class Pair{
    int vertex;
    String pathSoFar;

    public Pair(int vertex, String pathSoFar) {
        this.vertex = vertex;
        this.pathSoFar = pathSoFar;
    }
}
public class BFSTraversal {
    //Level order traversal, in this a level is iterated and so on.
    //Remove->Mark* ->Work ->Add*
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
        int src=0;
        ArrayDeque<Pair> queue=new ArrayDeque<>();
        queue.add(new Pair(src,src+""));

        while (queue.size()>0)
        {
            Pair removedPair = queue.removeFirst();
            if(visited[removedPair.vertex]==true)
            {
                continue;
            }
            visited[removedPair.vertex]=true;
            System.out.println(removedPair.vertex+" @ "+removedPair.pathSoFar);
            for (Edge edge :
                    graph[removedPair.vertex]) {
                if(visited[edge.neighbour]==false)
                {
                    queue.add(new Pair(edge.neighbour,removedPair.pathSoFar+edge.neighbour));
                }
            }

        }

    }
}
