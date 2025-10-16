package DSA.Graphs;

import java.util.ArrayList;
import java.util.List;
//1
public class BasicGraph {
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

        List<Edge>[] graph=new ArrayList[nodes];

        for (int i=0;i<nodes;i++)
        {
            graph[i]=new ArrayList<>();
        }

        for (int i=0;i<edges;i++)
        {
            String[] parts=detailList.get(i).split(" ");
            int n1=Integer.parseInt(parts[0]);
            int n2=Integer.parseInt(parts[1]);
            int wt=Integer.parseInt(parts[2]);

            graph[n1].add(new Edge(n1,n2,wt));
            graph[n2].add(new Edge(n2,n1,wt));
        }

        for (List<Edge> e:
             graph) {
            System.out.println(e);
        }



        //Is path there b/w src and dest
        int src=0;
        int dest=6;

        boolean[] visited=new boolean[nodes];
        System.out.println("Is path there between src and dest:"+hasPath(graph,src,dest,visited));

        String path=String.valueOf(src);
        boolean[] newVisited=new boolean[nodes];
        printAllPaths(graph,src,dest,newVisited,path);

    }

    private static void printAllPaths(List<Edge>[] graph, int src, int dest, boolean[] visited, String path) {
        if(src==dest) {
            System.out.println("Path:"+path);
            return;
        }

        if(graph==null)
            return;

        visited[src]=true;
        for (Edge edge : graph[src]) {
            if(visited[edge.neighbour]==false) {
                printAllPaths(graph, edge.neighbour, dest, visited, path + edge.neighbour);
            }
        }
        visited[src]=false;

    }

    private static boolean hasPath(List<Edge>[] graph, int src, int dest, boolean[] visited) {
        if(src==dest)
            return true;

        if(graph==null)
            return false;

        visited[src]=true;
        for (Edge edge : graph[src]) {
            if(visited[edge.neighbour]==false) {
                boolean hasNbrPath = hasPath(graph, edge.neighbour, dest, visited);
                if (hasNbrPath)
                    return true;
            }
        }
        return false;
    }
}
