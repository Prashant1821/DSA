package Practice.graph;


import java.util.*;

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
public class Bipartite {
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

        Integer[] visited=new Integer[nodes];
        Arrays.fill(visited,-1);
        Deque<Pair3> queue=new ArrayDeque<>();

        boolean isBipartite=false;
        for (int i=0;i<nodes;i++)
        {
            if(visited[i]==-1) {
                isBipartite = isBipartite(graph, visited, queue, i);
                if (!isBipartite) {
                    System.out.println("Not Bipartite");
                    return;
                }
            }
        }
        System.out.println("Bipartite");
    }

    private static boolean isBipartite(ArrayList<Edge>[] graph, Integer[] visited, Deque<Pair3> queue, int i) {
        queue.add(new Pair3(i, i +"",0));
        while (queue.size()>0)
        {
            Pair3 removedNode  = queue.removeFirst();
            if(visited[removedNode.vertex]!=-1)
            {
                if(visited[removedNode.vertex]!=removedNode.level)
                {
                    return false;
                }
            }
            visited[removedNode.vertex]=removedNode.level;
            for (Edge e :
                    graph[removedNode.vertex]) {
                if(visited[e.neighbour]==-1)
                {
                    queue.add(new Pair3(e.neighbour,removedNode.pathSoFar+e.neighbour,removedNode.level+1));
                }
            }
        }
        return true;
    }
}
