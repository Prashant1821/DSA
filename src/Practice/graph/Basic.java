package Practice.graph;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Basic {
    static class Edge{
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

        //The subsequent loop for (ArrayList<Edge> e : graph) iterates over each element in the graph array.
        // However, there’s a misunderstanding here:
        //The loop variable e is a local reference to each element in the array.
        //The line e = new ArrayList<>(); creates a new empty ArrayList<Edge>, but it doesn’t modify the original array element.
       /* for (ArrayList<Edge> e :
                graph) {
            e = new ArrayList<>();
        }*/
        for (int i=0;i<nodes;i++)
        {
            graph[i]=new ArrayList<>();
        }

        for (String details :
                detailList) {
            String[] s = details.split(" ");
            int n1= Integer.parseInt(s[0]);
            int n2= Integer.parseInt(s[1]);
            int wt= Integer.parseInt(s[2]);

            graph[n1].add(new Edge(n1,n2,wt));
            graph[n2].add(new Edge(n2,n1,wt));
        }


        for (ArrayList<Edge> e :
                graph) {
            System.out.println(e);
        }

        //Is there path between 0 to 6
        int src=0;
        int dest=6;

        boolean[] visited=new boolean[nodes];

        boolean hasPath = hasPath(graph, src, dest, visited);
        System.out.println("Is there a path between nodes 0 and 6:"+hasPath);

        boolean[] visited2=new boolean[nodes];
        String path=String.valueOf(src);
        allPathsBetweenSrcAndDest(graph,src,dest,visited2,path);

    }

    private static void allPathsBetweenSrcAndDest(ArrayList<Edge>[] graph, int src, int dest, boolean[] visited, String path) {
        if(graph.length==0)
            return;

        if(src==dest)
        {
            System.out.println("Path:"+path);
            return;
        }
        visited[src]=true;
        for (Edge e :
                graph[src]) {
            if(visited[e.neighbour]==false)
            {
                allPathsBetweenSrcAndDest(graph, e.neighbour, dest, visited, path+e.neighbour);
            }
        }
        visited[src]=false;
    }

    private static boolean hasPath(ArrayList<Edge>[] graph, int src, int dest, boolean[] visited) {
        if(graph.length==0)
            return false;

        if(src==dest)
        {
            return true;
        }
        visited[src]=true;
        for (Edge e :
                graph[src]) {
            if(visited[e.neighbour]==false)
            {
                boolean isDirectPathPresent = hasPath(graph, e.neighbour, dest, visited);
                if(isDirectPathPresent)
                {
                    return true;
                }
            }
        }
        return false;
    }
}
